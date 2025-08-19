package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet;

import X.AbstractC1506330pC0;
import X.C1216400heN;
import X.C2189241AfP;
import X.C2193291Alw;
import X.C2194521Anv;
import X.C2194541Anx;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC537170KvI;
import android.content.Context;
import android.text.TextUtils;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.RecommendPlaylist;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.external.RequestType;
import com.ss.android.ugc.aweme.music.MusicServiceController;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musiclist.PlaylistProvider;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class OpenFullSongMethod extends AbstractC1506330pC0 {
    public final String a;
    public final Lazy b;
    public final Lazy c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        EventBusWrapper.unregister(this);
        super.release();
    }

    public final MusicPlayHelper LIZIZ() {
        return (MusicPlayHelper) this.c.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenFullSongMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openFullSong";
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(contextProviderFactory, 155));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 201));
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        MobParam mobParam;
        boolean zOptBoolean;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            strOptString = params.optString("media");
            strOptString2 = params.optString("music_id");
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("music_extra");
            if (jSONObjectOptJSONObject == null || (strOptString3 = jSONObjectOptJSONObject.optString("enter_from", "")) == null) {
                strOptString3 = "";
            }
            if (jSONObjectOptJSONObject == null || (strOptString4 = jSONObjectOptJSONObject.optString("search_id", "")) == null) {
                strOptString4 = "";
            }
            if (jSONObjectOptJSONObject == null || (strOptString5 = jSONObjectOptJSONObject.optString("search_result_id", "")) == null) {
                strOptString5 = "";
            }
            mobParam = new MobParam();
            mobParam.buildEnterFrom("w_song_detail");
            mobParam.buildQueueName("recommend");
            mobParam.buildPageName("w_song_detail");
            mobParam.buildPreviousPage(strOptString3);
            HashMap<String, String> map = new HashMap<>();
            map.put("sub_page", strOptString3);
            try {
                if (!TextUtils.isEmpty(strOptString4) || !TextUtils.isEmpty(strOptString5)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("search_id", strOptString4);
                    jSONObject.put("search_result_id", strOptString5);
                    map.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.bul.ope65", "h", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            mobParam.buildExtra(map);
            if (jSONObjectOptJSONObject == null) {
                zOptBoolean = true;
            } else {
                zOptBoolean = jSONObjectOptJSONObject.optBoolean("playBackground", true);
            }
            Intrinsics.checkNotNull(strOptString2);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (strOptString2.length() > 0) {
                mobParam.setEnterMethod("full_song_link");
                LIZJ(strOptString2, mobParam, strOptString4, strOptString5);
            } else {
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    mobParam.setEnterMethod("full_song_player");
                    Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<MDMediaStruct>() { // from class: X.1Ap9
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    MDMediaStruct mDMediaStruct = (MDMediaStruct) objFromJson;
                    mDMediaStruct.getId();
                    LIZLLL(mDMediaStruct, mobParam, zOptBoolean, strOptString4, strOptString5);
                }
            }
            iReturn.onSuccess(new JSONObject());
        } catch (Throwable th3) {
            th = th3;
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.bul.ope65", "h", "java/lang/Throwable", ProfileManager.VERSION);
            iReturn.onFailed(0, th.getMessage());
        }
    }

    public final void LIZJ(String str, MobParam mobParam, String str2, String str3) {
        Context context;
        IDspHelper iDspHelperLJIIJ = DspHelper.LJIIJ();
        IContextProvider iContextProvider = (IContextProvider) this.b.getValue();
        if (iContextProvider != null && (context = (Context) iContextProvider.provideInstance()) != null) {
            String string = context.getString(R.string.__res_0x7f117939);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            RequestParam requestParam = new RequestParam();
            requestParam.buildMusicId(str);
            requestParam.buildRequestType(RequestType.SearchMusic);
            requestParam.buildScene(3);
            PageParam pageParam = new PageParam();
            pageParam.buildPageTitle(string);
            pageParam.buildEnablePreload(true);
            pageParam.buildEnableDialogSplit(true);
            pageParam.buildReleaseWhenExit(true);
            String string2 = context.getString(R.string.__res_0x7f117935);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            pageParam.buildCollectionSucceedToastString(string2);
            DspParam.CREATOR.getClass();
            C2193291Alw c2193291Alw = new C2193291Alw();
            c2193291Alw.LIZIZ(pageParam);
            c2193291Alw.LIZJ(requestParam);
            Intrinsics.checkNotNullParameter(mobParam, "mobParam");
            c2193291Alw.LIZ = mobParam;
            DspParam dspParam = new DspParam(c2193291Alw);
            MusicPlayHelper musicPlayHelperLIZIZ = LIZIZ();
            if (musicPlayHelperLIZIZ != null) {
                musicPlayHelperLIZIZ.vl1(new C1216400heN(0, mobParam.getEnterFrom(), true, str2, str3, mobParam.getEnterMethod(), mobParam.getPreviousPage(), (String) null, (JSONObject) null, 896));
            }
            IDspHelper.DefaultImpls.openDspPlayPage$default(iDspHelperLJIIJ, context, null, null, null, dspParam, false, 32, null);
        }
    }

    public final void LIZLLL(MDMediaStruct mDMediaStruct, MobParam mobParam, boolean z, String str, String str2) throws NumberFormatException {
        FragmentActivity fragmentActivity;
        MusicPlayHelper musicPlayHelperLIZIZ;
        String str3;
        InterfaceC2194801AoN interfaceC2194801AoNLJFF;
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        IDspHelper iDspHelperLJIIJ = DspHelper.LJIIJ();
        IContextProvider iContextProvider = (IContextProvider) this.b.getValue();
        Context context = null;
        if (iContextProvider != null) {
            context = (Context) iContextProvider.provideInstance();
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (musicPlayHelperLIZIZ = LIZIZ()) != null && (str3 = musicPlayHelperLIZIZ.g.LIZ) != null) {
            String string = fragmentActivity.getString(R.string.__res_0x7f117939);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            PageParam pageParam = new PageParam();
            pageParam.buildPageTitle(string);
            pageParam.buildReleaseWhenExit(false);
            pageParam.buildEnablePreload(false);
            pageParam.buildEnableDialogSplit(true);
            pageParam.buildRemoveNoOriginDataSet(true);
            String string2 = fragmentActivity.getString(R.string.__res_0x7f117935);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            pageParam.buildCollectionSucceedToastString(string2);
            DspParam.CREATOR.getClass();
            C2193291Alw c2193291Alw = new C2193291Alw();
            c2193291Alw.LIZIZ(pageParam);
            Intrinsics.checkNotNullParameter(mobParam, "mobParam");
            c2193291Alw.LIZ = mobParam;
            DspParam dspParam = new DspParam(c2193291Alw);
            MusicPlayHelper musicPlayHelperLIZIZ2 = LIZIZ();
            if (musicPlayHelperLIZIZ2 != null) {
                String id = mDMediaStruct.getId();
                if (id == null) {
                    id = "";
                }
                musicPlayHelperLIZIZ2.q = id;
            }
            MusicPlayHelper musicPlayHelperLIZIZ3 = LIZIZ();
            if (musicPlayHelperLIZIZ3 != null) {
                musicPlayHelperLIZIZ3.o = true;
            }
            MusicPlayHelper musicPlayHelperLIZIZ4 = LIZIZ();
            if (musicPlayHelperLIZIZ4 != null) {
                musicPlayHelperLIZIZ4.tl1("search", false).LJII();
            }
            String id2 = mDMediaStruct.getId();
            if (id2 != null) {
                long j = Long.parseLong(id2);
                MusicPlayHelper musicPlayHelperLIZIZ5 = LIZIZ();
                if (musicPlayHelperLIZIZ5 != null && musicPlayHelperLIZIZ5.dl1() == j) {
                    MusicPlayHelper musicPlayHelperLIZIZ6 = LIZIZ();
                    if (musicPlayHelperLIZIZ6 != null) {
                        musicPlayHelperLIZIZ6.vl1(new C1216400heN(0, mobParam.getEnterFrom(), true, str, str2, mobParam.getEnterMethod(), mobParam.getPreviousPage(), (String) null, (JSONObject) null, 896));
                    }
                } else {
                    C2194521Anv c2194521AnvLIZ = C2194541Anx.LIZ(mDMediaStruct, C2189241AfP.LJIIIIZZ);
                    if (c2194521AnvLIZ == null) {
                        return;
                    }
                    c2194521AnvLIZ.setSourceQueue("single");
                    MusicPlayHelper musicPlayHelperLIZIZ7 = LIZIZ();
                    if (musicPlayHelperLIZIZ7 != null) {
                        RecommendPlaylist playlist = PlaylistProvider.LIZJ().LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(c2194521AnvLIZ));
                        Intrinsics.checkNotNullParameter(playlist, "playlist");
                        MusicServiceController musicServiceController = musicPlayHelperLIZIZ7.g;
                        musicServiceController.getClass();
                        InterfaceC2194801AoN interfaceC2194801AoNLJFF2 = musicServiceController.LJFF();
                        if (interfaceC2194801AoNLJFF2 != null) {
                            interfaceC2194801AoNLJFF2.LJJJJZI(playlist);
                        }
                    }
                    MusicPlayHelper musicPlayHelperLIZIZ8 = LIZIZ();
                    if (musicPlayHelperLIZIZ8 != null) {
                        MusicPlayHelper.pl1(musicPlayHelperLIZIZ8, fragmentActivity, mDMediaStruct, z, new C1216400heN(0, mobParam.getEnterFrom(), true, str, str2, mobParam.getEnterMethod(), mobParam.getPreviousPage(), (String) null, (JSONObject) null, 896));
                    }
                }
                MusicPlayHelper musicPlayHelperLIZIZ9 = LIZIZ();
                if (musicPlayHelperLIZIZ9 != null && (interfaceC2194801AoNLJFF = musicPlayHelperLIZIZ9.g.LJFF()) != null && (interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJFF.LJIILIIL()) != null) {
                    interfaceC2195061AonLJIILIIL.setHasMore(true);
                }
                IDspHelper.DefaultImpls.openDspPlayPage$default(iDspHelperLJIIJ, fragmentActivity, str3, null, null, dspParam, false, 32, null);
            }
        }
    }
}
