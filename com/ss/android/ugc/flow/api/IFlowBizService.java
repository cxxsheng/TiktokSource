package com.ss.android.ugc.flow.api;

import X.C2249521CuR;
import X.C815390Vry;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.flow.api.ab.FlowSamplingReportEventConfig;
import com.ss.android.ugc.flow.api.auth.BizResponse;
import com.ss.android.ugc.flow.api.auth.FlowAuthData;
import com.ss.android.ugc.flow.impl.FlowBizServiceImpl;
import com.ss.android.ugc.flow.impl.FlowBizServiceImpl$getFlowBotInfoForSharePanel$1$1;
import com.ss.android.ugc.flow.impl.FlowInitDemandTask;
import com.ss.android.ugc.flow.impl.feed.FeedFlowModule;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public interface IFlowBizService {
    public static final Companion Companion = Companion.LIZ;

    boolean LIZ();

    boolean LIZIZ();

    void LIZJ(Context context, SharePackage sharePackage, IMContact iMContact, Function1<? super C2249521CuR, Unit> function1);

    boolean LIZLLL();

    boolean LJ(Aweme aweme, String str);

    FlowBizServiceImpl$getFlowBotInfoForSharePanel$1$1 LJFF();

    void LJI(Context context, Bundle bundle);

    void LJII(String str, boolean z, boolean z2, Function2<? super IFlowPluginService, ? super Bundle, Unit> function2);

    boolean LJIIIIZZ();

    FlowInitDemandTask LJIIIZ();

    void LJIIJ(String str, String str2, String str3);

    void LJIIJJI(Context context);

    boolean LJIIL();

    boolean LJIILIIL(Aweme aweme, String str);

    FeedFlowModule LJIILJJIL(int i, int i2);

    void LJIILL(Context context, Function0<Unit> function0);

    int LJIILLIIL(QModel qModel, String str);

    C815390Vry LJIIZILJ();

    void LJIJ();

    Object LJIJI(Context context, ViewGroup viewGroup);

    void LJIJJ(String str, IMContact iMContact, String str2, String str3, Function1<? super C2249521CuR, Unit> function1);

    boolean LJIJJLI();

    Object awaitPreSilentAuthTask(Continuation<? super Boolean> continuation);

    void cancelPreSilentAuthAndLaunch();

    void clearMemoryPreheatAuthData();

    void clearPreCacheLaunchResult();

    boolean enableChatPageViewPreloadOpt();

    boolean enableCloseFrequentlyReportEvent();

    boolean enableCreatorIdBugfix();

    boolean enableFlowCellTop();

    boolean enablePreSilentAuthAndLaunch();

    boolean fixTimeStamp();

    boolean forceClearSilentAuthKeva();

    int getBottomSheetDialogTheme();

    Drawable getDefaultAvatar();

    long getFlowSilentAuthExpireTaskCD();

    Pair<String, BizResponse> getPreCacheLaunchResult();

    FlowAuthData getPreheatAuthData(String str);

    boolean isConformCommonSetting();

    boolean isDoingPreSilentAuthTask();

    boolean isFlowEnableSilentAuth();

    boolean isFlowPluginReady();

    boolean isFlowSilentAuthExpireDowngrade();

    boolean isFlowSilentAuthParallelOptDowngrade();

    void markPluginAlreadySilentAuth();

    void recordClickEntranceFlagIfNeed();

    FlowSamplingReportEventConfig samplingReportEventConfig();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final String LIZIZ = "cvs_id";
        public static final String LIZJ = "timestamp";

        public final IFlowBizService get() {
            IFlowBizService iFlowBizServiceLJIL = FlowBizServiceImpl.LJIL();
            Intrinsics.checkNotNullExpressionValue(iFlowBizServiceLJIL, "getService(...)");
            return iFlowBizServiceLJIL;
        }
    }

    /* loaded from: classes13.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void doFlowInit$default(IFlowBizService iFlowBizService, String str, boolean z, boolean z2, Function2 function2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                if ((i & 4) != 0) {
                    z2 = false;
                }
                if ((i & 8) != 0) {
                    function2 = null;
                }
                iFlowBizService.LJII(str, z, z2, function2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doFlowInit");
        }
    }
}
