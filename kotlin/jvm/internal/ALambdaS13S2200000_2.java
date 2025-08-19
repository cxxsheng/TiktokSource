package kotlin.jvm.internal;

import X.C050A;
import X.C09L7;
import X.C1450305fG;
import X.C19273910Lu;
import X.C1972707hK;
import X.C2227308hI;
import X.C882420Ycn;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS2S2400000_2;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideApi;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public class ALambdaS13S2200000_2 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S2200000_2 aLambdaS13S2200000_2, Object obj) {
        String aid;
        String authorUid;
        String requestId;
        EventMapBuilder mobAsync = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
        mobAsync.appendParam("enter_from", aLambdaS13S2200000_2.s1);
        Aweme aweme = (Aweme) aLambdaS13S2200000_2.l2;
        Map<? extends String, ? extends String> map = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mobAsync.appendParam("group_id", aid);
        Aweme aweme2 = (Aweme) aLambdaS13S2200000_2.l2;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        mobAsync.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = (Aweme) aLambdaS13S2200000_2.l2;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        } else {
            requestId = null;
        }
        mobAsync.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        mobAsync.appendParam("btn_type", aLambdaS13S2200000_2.s0);
        Function0 function0 = (Function0) aLambdaS13S2200000_2.l3;
        if (function0 != null) {
            map = (Map) function0.invoke();
        }
        mobAsync.appendParam(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S2200000_2 aLambdaS13S2200000_2, Object obj) {
        String aid;
        String authorUid;
        EventMapBuilder mobAsync = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
        mobAsync.appendParam("enter_from", aLambdaS13S2200000_2.s1);
        Aweme aweme = (Aweme) aLambdaS13S2200000_2.l2;
        String requestId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mobAsync.appendParam("group_id", aid);
        Aweme aweme2 = (Aweme) aLambdaS13S2200000_2.l2;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        mobAsync.appendParam("author_id", authorUid);
        mobAsync.appendParam("btn_type", aLambdaS13S2200000_2.s0);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = (Aweme) aLambdaS13S2200000_2.l2;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        }
        mobAsync.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        mobAsync.appendParam((Map<? extends String, ? extends String>) ((Function0) aLambdaS13S2200000_2.l3).invoke());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S2200000_2 aLambdaS13S2200000_2, Object obj) throws Resources.NotFoundException {
        CharSequence text;
        TheaterGuideApi.Response result = (TheaterGuideApi.Response) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LJJLJLI()) {
            ((C050A) aLambdaS13S2200000_2.l3).LIZIZ(true);
            C09L7 c09l7 = C09L7.LIZ;
            FragmentActivity activity = (FragmentActivity) aLambdaS13S2200000_2.l2;
            String previousPage = aLambdaS13S2200000_2.s1;
            String enterFrom = aLambdaS13S2200000_2.s0;
            C050A callback = (C050A) aLambdaS13S2200000_2.l3;
            c09l7.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (!IPadCommonServiceDelegate.INSTANCE.isPad()) {
                BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(activity, null, null, false, false, 30, null);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(activity, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
                ACListenerS2S2400000_2 aCListenerS2S2400000_2 = new ACListenerS2S2400000_2(objectRef, activity, result, previousPage, enterFrom, callback, 0);
                CharSequence text2 = duxInfoPanelSingleBtnActionView.getResources().getText(R.string.__res_0x7f115629);
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                duxInfoPanelSingleBtnActionView.setBtnText(text2);
                duxInfoPanelSingleBtnActionView.setBtnOnClickListener(aCListenerS2S2400000_2);
                CharSequence charSequenceLJJLIIIJLJLI = result.LJJLIIIJLJLI();
                if (charSequenceLJJLIIIJLJLI == null) {
                    charSequenceLJJLIIIJLJLI = activity.getResources().getText(R.string.__res_0x7f11562c);
                }
                Intrinsics.checkNotNull(charSequenceLJJLIIIJLJLI);
                C1450305fG c1450305fGLJJLIIJ = result.LJJLIIJ();
                if (c1450305fGLJJLIIJ == null || (text = c1450305fGLJJLIIJ.LIZ()) == null) {
                    text = activity.getResources().getText(R.string.__res_0x7f11562a);
                }
                Intrinsics.checkNotNull(text);
                DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(activity, 0);
                duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
                ImageView topBannerView = duxInfoPanelView.getTopBannerView();
                topBannerView.getLayoutParams().width = -1;
                ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
                Context context = topBannerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                layoutParams.height = DuxUnitExtensionKt.LIZJ(context) / 2;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(result.LJJLIIIJLLLLLLLZ()));
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.intoImageView(topBannerView);
                lightenImageRequestBuilderLoad.callerId("TheaterGuideComponent");
                lightenImageRequestBuilderLoad.display();
                duxInfoPanelView.setTitle(charSequenceLJJLIIIJLJLI);
                duxInfoPanelView.setDesc(text);
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                builder.content(duxInfoPanelView);
                builder.allowHeaderFloating(true);
                builder.header(basicPanelDefaultHeader);
                builder.LJIIIZ = true;
                builder.LJJIIZ = new ACListenerS16S0200000_2(objectRef, callback, 774);
                ?? Build = builder.build();
                objectRef.element = Build;
                basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS0S1200000_2((Object) Build, callback, previousPage, 21));
                Build.show(activity.getSupportFragmentManager(), "");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
                eventMapBuilderNewBuilder.appendParam("enter_from", "lvideo_page");
                eventMapBuilderNewBuilder.appendParam("button_name", "add_lvideo_homepage");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideComponent", "com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideComponent", "showSpecificAddDialog", "(Landroidx/fragment/app/FragmentActivity;Lcom/ss/android/ugc/aweme/lvideo/theater/guide/TheaterGuideApi$Response;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/lvideo/theater/guide/SpecificAddGuideCallback;)V", "0");
                C09L7.LIZ().storeBoolean("theater_page_show_guide", false);
            }
        } else {
            ((C050A) aLambdaS13S2200000_2.l3).LIZIZ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S2200000_2 aLambdaS13S2200000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C19273910Lu c19273910Lu = (C19273910Lu) aLambdaS13S2200000_2.l3;
        c19273910Lu.LJJZ(c19273910Lu.j, "personal_punish_pub_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "close")));
        C19273910Lu c19273910Lu2 = (C19273910Lu) aLambdaS13S2200000_2.l3;
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView((FragmentActivity) aLambdaS13S2200000_2.l2, 0);
        String str = aLambdaS13S2200000_2.s1;
        String str2 = aLambdaS13S2200000_2.s0;
        C19273910Lu c19273910Lu3 = (C19273910Lu) aLambdaS13S2200000_2.l3;
        Context context = duxInfoPanelView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
        duxInfoPanelDoubleBtnActionView.configLeftBtn("取消", new ACListenerS40S0100000_2(c19273910Lu3, 3489));
        duxInfoPanelDoubleBtnActionView.configRightBtn("确认", new ACListenerS40S0100000_2(c19273910Lu3, 3490));
        duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
        duxInfoPanelView.setTitle(str);
        duxInfoPanelView.setDesc(str2);
        builder.content(duxInfoPanelView);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2((C19273910Lu) aLambdaS13S2200000_2.l3, 3491);
        builder.getClass();
        builder.LJJIIZ = aCListenerS40S0100000_2;
        builder.LJIIJJI = new ADListenerS696S0100000_2((C19273910Lu) aLambdaS13S2200000_2.l3, 14);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader((FragmentActivity) aLambdaS13S2200000_2.l2, null, null, false, false, 30, null);
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2((C19273910Lu) aLambdaS13S2200000_2.l3, 3492));
        builder.header(basicPanelDefaultHeader);
        builder.allowHeaderFloating(true);
        builder.LJIILL = true;
        c19273910Lu2.i = builder.build();
        DuxBasicPanel duxBasicPanel = ((C19273910Lu) aLambdaS13S2200000_2.l3).i;
        if (duxBasicPanel != null) {
            duxBasicPanel.show(((FragmentActivity) aLambdaS13S2200000_2.l2).getSupportFragmentManager(), "profile_account_notice_dialog");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S2200000_2(C19273910Lu c19273910Lu, FragmentActivity fragmentActivity, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = c19273910Lu;
        this.l2 = fragmentActivity;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S2200000_2(C050A c050a, FragmentActivity fragmentActivity, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = c050a;
        this.l2 = fragmentActivity;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S2200000_2(String str, String str2, Aweme aweme, String str3, Function0<? extends Map<String, String>> function0) {
        super(1);
        this.$t = function0;
        this.s1 = str;
        this.l2 = str2;
        this.s0 = aweme;
        this.l3 = str3;
    }
}
