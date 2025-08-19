package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC1216150hdy;
import X.C1163990gHq;
import X.C1181120gjT;
import X.C1185370gqK;
import X.C1216200he3;
import X.C1216290heC;
import X.C1216400heN;
import X.C2194581Ao1;
import X.C524630Kb4;
import X.C600602Ft;
import X.InterfaceC1216170he0;
import X.InterfaceC1216230he6;
import X.InterfaceC1216280heB;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2199161AvP;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class XSearchMusicActionMethod extends AbstractC1216150hdy implements StatefulMethod {
    public Map<String, ? extends Object> g;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 217));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 218));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 219));
    public final C1216200he3 h = new InterfaceC1216280heB() { // from class: X.0he3
        @Override // X.InterfaceC1216280heB
        public final void LIZ(double d, String musicId) {
            IBulletContainer iBulletContainer;
            Intrinsics.checkNotNullParameter(musicId, "musicId");
            XContextProviderFactory contextProviderFactory = this.LIZ.getContextProviderFactory();
            if (contextProviderFactory != null && (iBulletContainer = (IBulletContainer) C524630Kb4.LIZ(contextProviderFactory, IBulletContainer.class)) != null) {
                iBulletContainer.onEvent(new IEvent(this.LIZ, d) { // from class: X.0he2
                    public final JSONObject LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "musicPlaybackTime";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        JSONObject jSONObject = new JSONObject();
                        Map<String, ? extends Object> map = xSearchMusicActionMethod.g;
                        if (map != null) {
                            jSONObject.put("music_extra", C600602Ft.LIZIZ(map));
                        }
                        jSONObject.put("playback_time", d);
                        this.LIZ = jSONObject;
                    }
                });
            }
        }
    };
    public final List<Long> i = new ArrayList();
    public final List<C1216290heC> j = new ArrayList();

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        ((ArrayList) this.i).clear();
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            C1216290heC c1216290heC = (C1216290heC) it.next();
            MusicPlayHelper musicPlayHelper = (MusicPlayHelper) this.d.getValue();
            if (musicPlayHelper != null) {
                musicPlayHelper.rl1(c1216290heC);
            }
        }
        super.release();
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        FragmentActivity fragmentActivity;
        String id;
        Object objLIZ;
        boolean zBooleanValue;
        Object objLIZ2;
        String str;
        Object objLIZ3;
        String str2;
        Object objLIZ4;
        String str3;
        Object objLIZ5;
        String str4;
        int i;
        String str5;
        MutableLiveData<Integer> mutableLiveData;
        SearchStateViewModel searchStateViewModel;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value;
        NextLiveData<TabInfo> nextLiveDataZk1;
        TabInfo value2;
        Boolean bool;
        String id2;
        long jLongValue;
        Object objLIZ6;
        Object objLIZ7;
        String str6;
        Object objLIZ8;
        String str7;
        Object objLIZ9;
        String str8;
        Boolean bool2;
        IBulletContainer iBulletContainer;
        InterfaceC1216170he0 params = (InterfaceC1216170he0) xBaseParamModel;
        String str9 = "";
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            final MusicPlayHelper musicPlayHelper = (MusicPlayHelper) this.d.getValue();
            if (musicPlayHelper != null) {
                Context contextLIZ = C1185370gqK.LIZ(getContextProviderFactory());
                if ((contextLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLIZ) != null) {
                    String strOptString = params.toJSON().optString("media");
                    Map<String, ? extends Object> music_extra = params.getMusic_extra();
                    this.g = music_extra;
                    Intrinsics.checkNotNull(strOptString);
                    Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<MDMediaStruct>() { // from class: X.0he8
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    MDMediaStruct mDMediaStruct = (MDMediaStruct) objFromJson;
                    String id3 = mDMediaStruct.getId();
                    if (id3 != null) {
                        final long j = Long.parseLong(id3);
                        String strValueOf = String.valueOf(j);
                        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                        musicPlayHelper.q = strValueOf;
                        musicPlayHelper.r = this.h;
                        if (!((ArrayList) this.i).contains(Long.valueOf(j))) {
                            XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                            if (contextProviderFactory == null) {
                                iBulletContainer = null;
                            } else {
                                iBulletContainer = (IBulletContainer) C524630Kb4.LIZ(contextProviderFactory, IBulletContainer.class);
                            }
                            C1216290heC c1216290heC = new C1216290heC(j, music_extra, iBulletContainer);
                            c1216290heC.d = musicPlayHelper;
                            musicPlayHelper.b.observeForever(c1216290heC, false);
                            ((ArrayList) this.i).add(Long.valueOf(j));
                            ((ArrayList) this.j).add(c1216290heC);
                        }
                        String action = params.getAction();
                        int iHashCode = action.hashCode();
                        boolean zBooleanValue2 = true;
                        try {
                            if (iHashCode != 3443508) {
                                if (iHashCode != 3526264) {
                                    if (iHashCode == 106440182 && action.equals("pause")) {
                                        musicPlayHelper.ul1(false, false);
                                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1216230he6.class)), null, 2, null);
                                        return;
                                    }
                                    return;
                                }
                                if (action.equals("seek")) {
                                    C2194581Ao1 c2194581Ao1Cl1 = musicPlayHelper.cl1();
                                    if (c2194581Ao1Cl1 != null) {
                                        id2 = c2194581Ao1Cl1.getId();
                                    } else {
                                        id2 = null;
                                    }
                                    if (!Intrinsics.areEqual(id2, mDMediaStruct.getId())) {
                                        if (music_extra == null) {
                                            objLIZ6 = null;
                                        } else {
                                            objLIZ6 = C600602Ft.LIZ(music_extra, "playBackground");
                                        }
                                        if ((objLIZ6 instanceof Boolean) && (bool2 = (Boolean) objLIZ6) != null) {
                                            zBooleanValue2 = bool2.booleanValue();
                                        }
                                        if (music_extra == null) {
                                            objLIZ7 = null;
                                        } else {
                                            objLIZ7 = C600602Ft.LIZ(music_extra, "enter_from");
                                        }
                                        if (!(objLIZ7 instanceof String) || (str6 = (String) objLIZ7) == null) {
                                            str6 = "";
                                        }
                                        if (music_extra == null) {
                                            objLIZ8 = null;
                                        } else {
                                            objLIZ8 = C600602Ft.LIZ(music_extra, "search_id");
                                        }
                                        if (!(objLIZ8 instanceof String) || (str7 = (String) objLIZ8) == null) {
                                            str7 = "";
                                        }
                                        if (music_extra == null) {
                                            objLIZ9 = null;
                                        } else {
                                            objLIZ9 = C600602Ft.LIZ(music_extra, "search_result_id");
                                        }
                                        if (!(objLIZ9 instanceof String) || (str8 = (String) objLIZ9) == null) {
                                            str8 = "";
                                        }
                                        MusicPlayHelper.pl1(musicPlayHelper, fragmentActivity, mDMediaStruct, zBooleanValue2, new C1216400heN(0, str6, true, str7, str8, "full_song_player", str6, (String) null, (JSONObject) null, 896));
                                    }
                                    Number playback_time = params.getPlayback_time();
                                    if (playback_time != null) {
                                        jLongValue = playback_time.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    long j2 = jLongValue * 1000;
                                    InterfaceC2199161AvP interfaceC2199161AvP = new InterfaceC2199161AvP() { // from class: X.0hdz
                                        @Override // X.InterfaceC2199161AvP
                                        public final void LIZ(long j3, boolean z) {
                                            InterfaceC2194661Ao9 interfaceC2194661Ao9LJ;
                                            InterfaceC1216230he6 interfaceC1216230he6 = (InterfaceC1216230he6) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1216230he6.class));
                                            interfaceC1216230he6.setPlayback_time(Long.valueOf(j3));
                                            if (z) {
                                                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1216230he6, null, 2, null);
                                                if (musicPlayHelper.dl1() == j && (interfaceC2194661Ao9LJ = musicPlayHelper.g.LJ()) != null) {
                                                    interfaceC2194661Ao9LJ.resume(null);
                                                    return;
                                                }
                                                return;
                                            }
                                            callback.onFailure(0, "seek error", interfaceC1216230he6);
                                        }
                                    };
                                    InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = musicPlayHelper.g.LJ();
                                    if (interfaceC2194661Ao9LJ != null) {
                                        interfaceC2194661Ao9LJ.LIZIZ(j2, interfaceC2199161AvP);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (action.equals("play")) {
                                C2194581Ao1 c2194581Ao1Cl12 = musicPlayHelper.cl1();
                                if (c2194581Ao1Cl12 != null) {
                                    id = c2194581Ao1Cl12.getId();
                                } else {
                                    id = null;
                                }
                                if (Intrinsics.areEqual(id, mDMediaStruct.getId()) && (musicPlayHelper.el1() == PlaybackState.PLAYBACK_STATE_PAUSED || musicPlayHelper.el1() == PlaybackState.PLAYBACK_STATE_PLAYING || musicPlayHelper.el1() == PlaybackState.PLAYBACK_STATE_START)) {
                                    InterfaceC2194661Ao9 interfaceC2194661Ao9LJ2 = musicPlayHelper.g.LJ();
                                    if (interfaceC2194661Ao9LJ2 != null) {
                                        interfaceC2194661Ao9LJ2.resume(null);
                                    }
                                } else {
                                    if (music_extra == null) {
                                        objLIZ = null;
                                    } else {
                                        objLIZ = C600602Ft.LIZ(music_extra, "playBackground");
                                    }
                                    if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
                                        zBooleanValue = bool.booleanValue();
                                    } else {
                                        zBooleanValue = true;
                                    }
                                    if (music_extra == null) {
                                        objLIZ2 = null;
                                    } else {
                                        objLIZ2 = C600602Ft.LIZ(music_extra, "enter_from");
                                    }
                                    if (!(objLIZ2 instanceof String) || (str = (String) objLIZ2) == null) {
                                        str = "";
                                    }
                                    if (music_extra == null) {
                                        objLIZ3 = null;
                                    } else {
                                        objLIZ3 = C600602Ft.LIZ(music_extra, "search_id");
                                    }
                                    if (!(objLIZ3 instanceof String) || (str2 = (String) objLIZ3) == null) {
                                        str2 = "";
                                    }
                                    if (music_extra == null) {
                                        objLIZ4 = null;
                                    } else {
                                        objLIZ4 = C600602Ft.LIZ(music_extra, "search_result_id");
                                    }
                                    if (!(objLIZ4 instanceof String) || (str3 = (String) objLIZ4) == null) {
                                        str3 = "";
                                    }
                                    if (music_extra == null) {
                                        objLIZ5 = null;
                                    } else {
                                        objLIZ5 = C600602Ft.LIZ(music_extra, "music_play_tab");
                                    }
                                    if (!(objLIZ5 instanceof String) || (str4 = (String) objLIZ5) == null) {
                                        str4 = "music";
                                    }
                                    TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity);
                                    SearchTabStatusViewModel searchTabStatusViewModel = (SearchTabStatusViewModel) this.f.getValue();
                                    if (searchTabStatusViewModel != null && (nextLiveDataZk1 = searchTabStatusViewModel.Zk1()) != null && (value2 = nextLiveDataZk1.getValue()) != null) {
                                        i = value2.LIZ;
                                    } else {
                                        i = -1;
                                    }
                                    TabFeedModel tabFeedModelZk1 = tabFeedManagerLIZ.Zk1(i);
                                    if (tabFeedModelZk1 != null) {
                                        str5 = tabFeedModelZk1.tabType;
                                    } else {
                                        str5 = null;
                                    }
                                    if (!Intrinsics.areEqual(str5, str4) || ((searchStateViewModel = (SearchStateViewModel) this.e.getValue()) != null && (mutableLiveData2 = searchStateViewModel.searchState) != null && (value = mutableLiveData2.getValue()) != null && value.intValue() == 3)) {
                                        Integer value3 = null;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("ignore play curTab is ");
                                        sb.append(str5);
                                        sb.append(" playTab is ");
                                        sb.append(str4);
                                        sb.append(" searchState = ");
                                        SearchStateViewModel searchStateViewModel2 = (SearchStateViewModel) this.e.getValue();
                                        if (searchStateViewModel2 != null && (mutableLiveData = searchStateViewModel2.searchState) != null) {
                                            value3 = mutableLiveData.getValue();
                                        }
                                        sb.append(value3);
                                        C1181120gjT.LIZLLL("PlayMusicBridge", StringBuilderCache.release(sb));
                                        return;
                                    }
                                    MusicPlayHelper.pl1(musicPlayHelper, fragmentActivity, mDMediaStruct, zBooleanValue, new C1216400heN(0, str, true, str2, str3, "full_song_player", str, (String) null, (JSONObject) null, 896));
                                }
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1216230he6.class)), null, 2, null);
                            }
                        } catch (Throwable th) {
                            th = th;
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.xb.id.xse6", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            String message = th.getMessage();
                            if (message != null) {
                                str9 = message;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, str9, null, 4, null);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
