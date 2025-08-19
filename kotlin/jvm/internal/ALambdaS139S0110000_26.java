package kotlin.jvm.internal;

import X.C1189180gwT;
import X.C1197400h9j;
import X.C1198020hAj;
import X.C1199050hCO;
import X.C1200500hEj;
import X.C1210830hVO;
import X.C1211330hWC;
import X.C19RT;
import android.text.method.MovementMethod;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.mammon.speechsdk.SAMICore;
import com.mammon.speechsdk.enums.SAMICoreDataType;
import com.mammon.speechsdk.enums.SAMICorePropertyId;
import com.mammon.speechsdk.structures.SAMICoreProperty;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingLynxServiceImpl;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchKeyboardViewModel;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.AIParseContentContainer;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.SAMICoreVoiceAssistant;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public class ALambdaS139S0110000_26 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0110000_26(boolean z, C1197400h9j c1197400h9j, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = c1197400h9j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0110000_26(boolean z, AIParseContentContainer aIParseContentContainer, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = aIParseContentContainer;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS139S0110000_26 aLambdaS139S0110000_26) {
        ((MarketingLynxServiceImpl) aLambdaS139S0110000_26.l0).LIZ(aLambdaS139S0110000_26.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS139S0110000_26 aLambdaS139S0110000_26) {
        ((VideoSearchTagPresenter) aLambdaS139S0110000_26.l0).T(aLambdaS139S0110000_26.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS139S0110000_26 aLambdaS139S0110000_26) {
        LiveData liveData;
        SearchKeyboardViewModel searchKeyboardViewModelRW = ((SearchResultFragment) aLambdaS139S0110000_26.l0).RW();
        if (searchKeyboardViewModelRW != null && (liveData = (LiveData) searchKeyboardViewModelRW.g.getValue()) != null) {
            liveData.setValue(Boolean.valueOf(aLambdaS139S0110000_26.z1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS139S0110000_26 aLambdaS139S0110000_26) {
        MovementMethod movementMethodLIZ;
        ScrollMentionTextView scrollMentionTextViewLIZLLL = C19RT.LIZLLL((MensaContext) aLambdaS139S0110000_26.l0);
        if (scrollMentionTextViewLIZLLL != null) {
            if (aLambdaS139S0110000_26.z1) {
                movementMethodLIZ = C1211330hWC.LIZ;
            } else {
                movementMethodLIZ = C1210830hVO.LIZ();
            }
            scrollMentionTextViewLIZLLL.setMovementMethod(movementMethodLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS139S0110000_26 aLambdaS139S0110000_26) {
        C1198020hAj c1198020hAj;
        Integer numValueOf;
        C1189180gwT c1189180gwT;
        PhotoSearchUIConfig photoSearchUIConfig;
        boolean z = true;
        if ((!aLambdaS139S0110000_26.z1 || (c1189180gwT = ((C1197400h9j) aLambdaS139S0110000_26.l0).g) == null || (photoSearchUIConfig = c1189180gwT.b) == null || photoSearchUIConfig.getNoCropImage()) && (c1198020hAj = ((C1197400h9j) aLambdaS139S0110000_26.l0).d) != null && (numValueOf = Integer.valueOf(c1198020hAj.a)) != null && (numValueOf.intValue() == 3 || numValueOf.intValue() == 4)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS139S0110000_26 aLambdaS139S0110000_26) {
        AIParseContentContainer aIParseContentContainer;
        VideoItemParams videoItemParams;
        Fragment fragment;
        FragmentActivity activity;
        if (aLambdaS139S0110000_26.z1 && (videoItemParams = (aIParseContentContainer = (AIParseContentContainer) aLambdaS139S0110000_26.l0).a) != null && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            View view = aIParseContentContainer.f9862t;
            if (view != null) {
                ViewExtensionsKt.LJIIIZ(view);
            }
            aIParseContentContainer.f9862t = null;
            View view2 = new View(activity);
            view2.setBackgroundResource(R.color.__res_0x7f060261);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new ViewGroup.LayoutParams(-1, -1));
            viewGroup.addView(view2);
            aIParseContentContainer.f9862t = view2;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS139S0110000_26 aLambdaS139S0110000_26) {
        ((SearchAIInputEditBar) aLambdaS139S0110000_26.l0).LJIIIIZZ.setVisibility(0);
        ((SearchAIInputEditBar) aLambdaS139S0110000_26.l0).LJIILJJIL.setVisibility(4);
        if (((SearchAIInputEditBar) aLambdaS139S0110000_26.l0).LJII() && !aLambdaS139S0110000_26.z1) {
            ((SearchAIInputEditBar) aLambdaS139S0110000_26.l0).LJIIJJI.setVisibility(0);
            ((SearchAIInputEditBar) aLambdaS139S0110000_26.l0).LJIIL.setVisibility(4);
            ((SearchAIInputEditBar) aLambdaS139S0110000_26.l0).LJIILJJIL.setVisibility(0);
        } else {
            ((SearchAIInputEditBar) aLambdaS139S0110000_26.l0).LJIILJJIL.setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS139S0110000_26 aLambdaS139S0110000_26) {
        C1199050hCO c1199050hCO;
        Integer numValueOf;
        C1189180gwT c1189180gwT;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoSearchModel photoSearchModel = ((PhotoSearchResultFragment) aLambdaS139S0110000_26.l0).g;
        PhotoEnterModel photoEnterModel = null;
        if (photoSearchModel != null) {
            photoEnterModel = photoSearchModel.d;
        }
        boolean z = true;
        if (!Utils.LJIIJJI(photoEnterModel) && ((!aLambdaS139S0110000_26.z1 || (c1189180gwT = ((PhotoSearchResultFragment) aLambdaS139S0110000_26.l0).h) == null || (photoSearchUIConfig = c1189180gwT.b) == null || photoSearchUIConfig.getNoCropImage()) && (c1199050hCO = ((PhotoSearchResultFragment) aLambdaS139S0110000_26.l0).e) != null && (numValueOf = Integer.valueOf(c1199050hCO.a)) != null && (numValueOf.intValue() == 3 || numValueOf.intValue() == 4))) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS139S0110000_26 aLambdaS139S0110000_26) {
        C1199050hCO c1199050hCO;
        Integer numValueOf;
        C1189180gwT c1189180gwT;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoSearchModelV1 photoSearchModelV1 = ((PhotoSearchResultV1Fragment) aLambdaS139S0110000_26.l0).g;
        PhotoEnterModel photoEnterModel = null;
        if (photoSearchModelV1 != null) {
            photoEnterModel = photoSearchModelV1.e;
        }
        boolean z = true;
        if (!Utils.LJIIJJI(photoEnterModel) && ((!aLambdaS139S0110000_26.z1 || (c1189180gwT = ((PhotoSearchResultV1Fragment) aLambdaS139S0110000_26.l0).h) == null || (photoSearchUIConfig = c1189180gwT.b) == null || photoSearchUIConfig.getNoCropImage()) && (c1199050hCO = ((PhotoSearchResultV1Fragment) aLambdaS139S0110000_26.l0).e) != null && (numValueOf = Integer.valueOf(c1199050hCO.a)) != null && (numValueOf.intValue() == 3 || numValueOf.intValue() == 4))) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS139S0110000_26 aLambdaS139S0110000_26) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SAMICoreVoiceAssistant sAMICoreVoiceAssistant = (SAMICoreVoiceAssistant) aLambdaS139S0110000_26.l0;
        sAMICoreVoiceAssistant.getClass();
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Finish_Task;
        SAMICoreDataType sAMICoreDataType = SAMICoreDataType.SAMICoreDataType_Null;
        sAMICoreProperty.type = sAMICoreDataType;
        SAMICore sAMICore = sAMICoreVoiceAssistant.LIZIZ;
        SAMICorePropertyId sAMICorePropertyId = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant;
        int iSAMICoreSetProperty = sAMICore.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceAssistant");
        sb.append(" finishTask currentTaskId:");
        sb.append(sAMICoreVoiceAssistant.LIZJ);
        sb.append(" chatJson:");
        sb.append(sAMICoreVoiceAssistant.LJ);
        C1200500hEj.LIZ(StringBuilderCache.release(sb));
        if (iSAMICoreSetProperty != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VoiceAssistant");
            sb2.append(" send FinishTask failed ret:");
            sb2.append(iSAMICoreSetProperty);
            sb2.append(" 记录的taskId:");
            sb2.append(sAMICoreVoiceAssistant.LIZLLL);
            C1200500hEj.LIZLLL(StringBuilderCache.release(sb2));
        }
        SAMICoreVoiceAssistant sAMICoreVoiceAssistant2 = (SAMICoreVoiceAssistant) aLambdaS139S0110000_26.l0;
        sAMICoreVoiceAssistant2.getClass();
        SAMICoreProperty sAMICoreProperty2 = new SAMICoreProperty();
        sAMICoreProperty2.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Stop_Ws_Connect;
        sAMICoreProperty2.type = sAMICoreDataType;
        int iSAMICoreSetProperty2 = sAMICoreVoiceAssistant2.LIZIZ.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VoiceAssistant");
        sb3.append(" stopConnectToNetwork currentTaskId:");
        sb3.append(sAMICoreVoiceAssistant2.LIZJ);
        sb3.append(" chatJson:");
        sb3.append(sAMICoreVoiceAssistant2.LJ);
        C1200500hEj.LIZ(StringBuilderCache.release(sb3));
        if (iSAMICoreSetProperty2 != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VoiceAssistant");
            sb4.append(" stop WebSocket failed ret:");
            sb4.append(iSAMICoreSetProperty2);
            sb4.append(" 记录的taskId:");
            sb4.append(sAMICoreVoiceAssistant2.LIZLLL);
            C1200500hEj.LIZLLL(StringBuilderCache.release(sb4));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        int iSAMICoreDestroyHandle = ((SAMICoreVoiceAssistant) aLambdaS139S0110000_26.l0).LIZIZ.SAMICoreDestroyHandle();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("releaseSAMI shouldRunOnSubThread:");
        sb5.append(aLambdaS139S0110000_26.z1);
        sb5.append(" release总耗时：");
        sb5.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
        sb5.append(" destroyHandle耗时：");
        sb5.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
        sb5.append(" destroyHandle结果：");
        sb5.append(iSAMICoreDestroyHandle);
        C1200500hEj.LIZIZ("VoiceAssistant", StringBuilderCache.release(sb5));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0110000_26(VideoSearchTagPresenter videoSearchTagPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoSearchTagPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0110000_26(PhotoSearchResultV1Fragment photoSearchResultV1Fragment, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = photoSearchResultV1Fragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0110000_26(MarketingLynxServiceImpl marketingLynxServiceImpl, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = marketingLynxServiceImpl;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0110000_26(SearchResultFragment searchResultFragment, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchResultFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0110000_26(PhotoSearchResultFragment photoSearchResultFragment, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = photoSearchResultFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0110000_26(SearchAIInputEditBar searchAIInputEditBar, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchAIInputEditBar;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0110000_26(MensaContext mensaContext, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = mensaContext;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S0110000_26(SAMICoreVoiceAssistant sAMICoreVoiceAssistant, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = sAMICoreVoiceAssistant;
        this.z1 = z;
    }
}
