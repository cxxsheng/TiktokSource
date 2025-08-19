package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet;

import X.AbstractC1506330pC0;
import X.C1166420gLl;
import X.C1215990hdi;
import X.C1216400heN;
import X.InterfaceC537170KvI;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.PlayMusicBridge;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class PlayMusicBridge extends AbstractC1506330pC0 {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final List<Long> d;
    public final List<C1215990hdi> e;
    public final String f;
    public long g;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.f;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            C1215990hdi c1215990hdi = (C1215990hdi) it.next();
            MusicPlayHelper musicPlayHelper = (MusicPlayHelper) this.c.getValue();
            if (musicPlayHelper != null) {
                musicPlayHelper.rl1(c1215990hdi);
            }
        }
        super.release();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayMusicBridge(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, 156));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, 157));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 202));
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = "playMusic";
        this.g = -1L;
    }

    public final Music LIZIZ(String str, JSONObject jSONObject) {
        Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), str, new TypeToken<Music>() { // from class: X.0hdj
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        Music music = (Music) objFromJson;
        Lazy lazy = SearchTools.LIZ;
        String strOptString = jSONObject.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        music.setId(SearchTools.LJIL(strOptString, 0L));
        return music;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String strOptString = params.optString("music");
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("music_extra");
            if (strOptString != null && jSONObjectOptJSONObject != null) {
                LIZJ(LIZIZ(strOptString, jSONObjectOptJSONObject), jSONObjectOptJSONObject);
            }
            iReturn.onSuccess(new JSONArray());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.pla115", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "PlayMusicBridge");
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZJ(final Music music, final JSONObject jSONObject) {
        FragmentActivity fragmentActivity;
        MusicPlayHelper musicPlayHelper = (MusicPlayHelper) this.c.getValue();
        if (musicPlayHelper == null) {
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("playBackground", false);
        String strOptString = jSONObject.optString("enter_from", "");
        String strOptString2 = jSONObject.optString("search_id", "");
        String strOptString3 = jSONObject.optString("search_result_id", "");
        if (!musicPlayHelper.ll1(music.getId()) && !musicPlayHelper.kl1(music.getId())) {
            IContextProvider iContextProvider = (IContextProvider) this.a.getValue();
            Context context = null;
            if (iContextProvider != null) {
                context = (Context) iContextProvider.provideInstance();
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                if (!((ArrayList) this.d).contains(Long.valueOf(music.getId()))) {
                    Observer<Pair<? extends Integer, ? extends Long>> observer = new Observer<Pair<? extends Integer, ? extends Long>>(this, music, jSONObject) { // from class: X.0hdi
                        public final Music a;
                        public final JSONObject b;
                        public final /* synthetic */ PlayMusicBridge c;

                        public final void LIZ(String str) throws JSONException {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("id_str", str);
                            jSONObject2.put("music_extra", this.b);
                            EventBusWrapper.post(new C786990UnG("playMusicEnd", jSONObject2));
                        }

                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) throws JSONException {
                            Pair pair = (Pair) obj;
                            if (pair != null) {
                                PlayMusicBridge playMusicBridge = this.c;
                                long id = this.a.getId();
                                if (((Number) pair.getSecond()).longValue() == -1) {
                                    LIZ(String.valueOf(((Number) pair.getSecond()).longValue()));
                                    playMusicBridge.g = -1L;
                                    MusicPlayHelper musicPlayHelper2 = (MusicPlayHelper) playMusicBridge.c.getValue();
                                    if (musicPlayHelper2 != null) {
                                        musicPlayHelper2.rl1(this);
                                    }
                                    ((ArrayList) playMusicBridge.d).remove(Long.valueOf(id));
                                    ((ArrayList) playMusicBridge.e).remove(this);
                                }
                                if (((Number) pair.getSecond()).longValue() == id) {
                                    int iIntValue = ((Number) pair.getFirst()).intValue();
                                    String str = "";
                                    if (iIntValue != 0) {
                                        if (iIntValue != 1) {
                                            if (iIntValue != 2) {
                                                if (iIntValue == 3) {
                                                    if (playMusicBridge.g != id) {
                                                        String mid = this.a.getMid();
                                                        if (mid != null) {
                                                            str = mid;
                                                        }
                                                        LIZ(str);
                                                        return;
                                                    }
                                                    playMusicBridge.g = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            String mid2 = this.a.getMid();
                                            if (mid2 != null) {
                                                str = mid2;
                                            }
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put("id_str", str);
                                            jSONObject2.put("music_extra", this.b);
                                            EventBusWrapper.post(new C786990UnG("playMusicStart", jSONObject2));
                                            return;
                                        }
                                        String mid3 = this.a.getMid();
                                        if (mid3 != null) {
                                            str = mid3;
                                        }
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("id_str", str);
                                        jSONObject3.put("music_extra", this.b);
                                        EventBusWrapper.post(new C786990UnG("playMusicLoading", jSONObject3));
                                        return;
                                    }
                                    String mid4 = this.a.getMid();
                                    if (mid4 != null) {
                                        str = mid4;
                                    }
                                    LIZ(str);
                                    playMusicBridge.g = id;
                                }
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(music, "mMusic");
                            Intrinsics.checkNotNullParameter(jSONObject, "mMusicExtra");
                            this.c = this;
                            this.a = music;
                            this.b = jSONObject;
                        }
                    };
                    musicPlayHelper.Yk1(fragmentActivity, observer);
                    ((ArrayList) this.d).add(Long.valueOf(music.getId()));
                    ((ArrayList) this.e).add(observer);
                }
                PlayMode playMode = PlayMode.SINGLE_LOOP;
                Intrinsics.checkNotNull(strOptString);
                Intrinsics.checkNotNull(strOptString2);
                Intrinsics.checkNotNull(strOptString3);
                MusicPlayHelper.ol1(musicPlayHelper, fragmentActivity, music, zOptBoolean, playMode, new C1216400heN(0, strOptString, true, strOptString2, strOptString3, "full_song_player", strOptString, (String) null, (JSONObject) null, 896), false, 96);
                return;
            }
            return;
        }
        musicPlayHelper.ul1(false, false);
    }
}
