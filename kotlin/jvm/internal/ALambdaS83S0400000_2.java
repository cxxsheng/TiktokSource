package kotlin.jvm.internal;

import X.C052Y;
import X.C1109750esM;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1900440zRf;
import X.C565380Lzh;
import Y.ACListenerS1S0400000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.FeedConvertFeedbackSheetComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ConvertPopupInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.utils.SelfFansGroupTitleBarAnimateHelper;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.MergedOriginMusicListNewStyleFragment;
import com.ss.android.ugc.aweme.music.luna.LunaOriginMusicListFragment;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneScene;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public class ALambdaS83S0400000_2 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS1S0400000_2((FragmentActivity) aLambdaS83S0400000_2.l1, (FeedConvertFeedbackSheetComponent) aLambdaS83S0400000_2.l3, (Aweme) aLambdaS83S0400000_2.l0, (ConvertPopupInfo) aLambdaS83S0400000_2.l2, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS1S0400000_2((FragmentActivity) aLambdaS83S0400000_2.l1, (FeedConvertFeedbackSheetComponent) aLambdaS83S0400000_2.l3, (Aweme) aLambdaS83S0400000_2.l0, (ConvertPopupInfo) aLambdaS83S0400000_2.l2, 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText(((C052Y) aLambdaS83S0400000_2.l1).LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS1S0400000_2((C052Y) aLambdaS83S0400000_2.l1, (C1109750esM) aLambdaS83S0400000_2.l3, (DuxPopupNotice.Builder) aLambdaS83S0400000_2.l2, (FragmentActivity) aLambdaS83S0400000_2.l0, 20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        ((SelfFansGroupTitleBarAnimateHelper) aLambdaS83S0400000_2.l3).LLJJJIL(((Ref.IntRef) aLambdaS83S0400000_2.l1).element, (Fragment) aLambdaS83S0400000_2.l0);
        if (((Boolean) obj).booleanValue()) {
            String str = ((SelfFansGroupViewModel) aLambdaS83S0400000_2.l2).F;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("action_type", "show");
            c1849320y7D.LJJIFFI("enter_from", str);
            C1866710yZG.LJFF("display_public_group_banner", c1849320y7D.builder());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText(C1900440zRf.LJFF(R.string.__res_0x7f116fb0));
        duxButton.setTextColor(C1900440zRf.LIZ(R.color.__res_0x7f060941, null));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS1S0400000_2((DuxPopupNotice.Builder) aLambdaS83S0400000_2.l1, (FragmentActivity) aLambdaS83S0400000_2.l0, (Track) aLambdaS83S0400000_2.l2, (MergedOriginMusicListNewStyleFragment) aLambdaS83S0400000_2.l3, 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageTintList(null);
        imageView.setImageDrawable(C1900440zRf.LJ(R.drawable.__res_0x7f084fb4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS1S0400000_2((DuxPopupNotice.Builder) aLambdaS83S0400000_2.l1, (FragmentActivity) aLambdaS83S0400000_2.l0, (Track) aLambdaS83S0400000_2.l2, (MergedOriginMusicListNewStyleFragment) aLambdaS83S0400000_2.l3, 28));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText(C1900440zRf.LJFF(R.string.__res_0x7f116fb0));
        duxButton.setTextColor(C1900440zRf.LIZ(R.color.__res_0x7f060941, null));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS1S0400000_2((DuxPopupNotice.Builder) aLambdaS83S0400000_2.l1, (FragmentActivity) aLambdaS83S0400000_2.l0, (Track) aLambdaS83S0400000_2.l2, (LunaOriginMusicListFragment) aLambdaS83S0400000_2.l3, 29));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageTintList(null);
        imageView.setImageDrawable(C1900440zRf.LJ(R.drawable.__res_0x7f084fb4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS1S0400000_2((DuxPopupNotice.Builder) aLambdaS83S0400000_2.l1, (FragmentActivity) aLambdaS83S0400000_2.l0, (Track) aLambdaS83S0400000_2.l2, (LunaOriginMusicListFragment) aLambdaS83S0400000_2.l3, 30));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        if (((Number) obj).intValue() == 0) {
            DmtTextView dmtTextView = ((InfiniVoiceCloneScene) aLambdaS83S0400000_2.l3).l;
            if (dmtTextView != null) {
                dmtTextView.setText((CharSequence) aLambdaS83S0400000_2.l2);
            }
            ((DialogInterface) aLambdaS83S0400000_2.l1).dismiss();
        } else {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b7e4, (FragmentActivity) aLambdaS83S0400000_2.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        View view = (View) aLambdaS83S0400000_2.l2;
        if (view != null) {
            SettingBottomPushSwitchDialog settingBottomPushSwitchDialog = (SettingBottomPushSwitchDialog) aLambdaS83S0400000_2.l0;
            Intrinsics.checkNotNull(bool);
            settingBottomPushSwitchDialog.setChecked(view, bool.booleanValue());
        }
        View view2 = (View) aLambdaS83S0400000_2.l1;
        if (view2 != null) {
            SettingBottomPushSwitchDialog settingBottomPushSwitchDialog2 = (SettingBottomPushSwitchDialog) aLambdaS83S0400000_2.l0;
            Intrinsics.checkNotNull(bool);
            settingBottomPushSwitchDialog2.setSwitchedAndTextEnable(view2, bool.booleanValue());
        }
        View view3 = (View) aLambdaS83S0400000_2.l3;
        if (view3 != null) {
            SettingBottomPushSwitchDialog settingBottomPushSwitchDialog3 = (SettingBottomPushSwitchDialog) aLambdaS83S0400000_2.l0;
            Intrinsics.checkNotNull(bool);
            settingBottomPushSwitchDialog3.setSwitchedAndTextEnable(view3, bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, com.bytedance.dux.panel.DuxBasicPanel] */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS83S0400000_2 aLambdaS83S0400000_2, Object obj) {
        Uri uri = (Uri) obj;
        if (uri != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS83S0400000_2.l2;
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView((Context) aLambdaS83S0400000_2.l0, 0);
            Context context = (Context) aLambdaS83S0400000_2.l0;
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS83S0400000_2.l2;
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(context, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS40S0100000_2(objectRef2, 4387));
            duxInfoPanelSingleBtnActionView.setBtnText("我知道了");
            duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
            ImageView topBannerView = duxInfoPanelView.getTopBannerView();
            ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = -1;
                Context context2 = duxInfoPanelView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                marginLayoutParams.height = DuxUnitExtensionKt.LIZJ(context2) / 2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topBannerView, marginLayoutParams);
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
                lightenImageRequestBuilderLIZJ.intoImageView(duxInfoPanelView.getTopBannerView());
                lightenImageRequestBuilderLIZJ.autoPlayAnimations(true);
                lightenImageRequestBuilderLIZJ.display();
                if (PadLongPressSpeedExperiment.LIZ().LIZ()) {
                    duxInfoPanelView.setTitle("点击更多按钮添加「稍后再看」");
                } else {
                    duxInfoPanelView.setTitle("长按视频添加「稍后再看」");
                }
                duxInfoPanelView.setDesc("后续可在「首页侧边栏」找到");
                builder.content(duxInfoPanelView);
                builder.allowHeaderFloating(true);
                BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader((Context) aLambdaS83S0400000_2.l0, null, null, false, false, 30, null);
                basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2((Ref.ObjectRef) aLambdaS83S0400000_2.l2, 4388));
                builder.header(basicPanelDefaultHeader);
                objectRef.element = builder.build();
                DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aLambdaS83S0400000_2.l2).element;
                if (dialogFragment != null) {
                    dialogFragment.show((FragmentManager) aLambdaS83S0400000_2.l1, "");
                }
                ((C565380Lzh) aLambdaS83S0400000_2.l3).getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_recommend");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_later_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.component.WatchLaterDetailFeedComponent", "com.ss.android.ugc.aweme.watchlater.component.WatchLaterDetailFeedComponent", "mobGuideShow", "()V", "0");
                WatchLaterRecommendVM.f.storeLong("watch_later_rec_inner_guide_timestamp", System.currentTimeMillis());
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0400000_2(DuxPopupNotice.Builder builder, MergedOriginMusicListNewStyleFragment mergedOriginMusicListNewStyleFragment, FragmentActivity fragmentActivity, Track track, int i) {
        super(1);
        this.$t = i;
        this.l1 = builder;
        this.l3 = mergedOriginMusicListNewStyleFragment;
        this.l0 = fragmentActivity;
        this.l2 = track;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0400000_2(FragmentActivity fragmentActivity, ConvertPopupInfo convertPopupInfo, FeedConvertFeedbackSheetComponent feedConvertFeedbackSheetComponent, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l2 = convertPopupInfo;
        this.l3 = feedConvertFeedbackSheetComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0400000_2(InfiniVoiceCloneScene infiniVoiceCloneScene, CharSequence charSequence, DialogInterface dialogInterface, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l3 = infiniVoiceCloneScene;
        this.l2 = charSequence;
        this.l1 = dialogInterface;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0400000_2(C052Y c052y, FragmentActivity fragmentActivity, C1109750esM c1109750esM, DuxPopupNotice.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l1 = c052y;
        this.l0 = fragmentActivity;
        this.l3 = c1109750esM;
        this.l2 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0400000_2(SelfFansGroupTitleBarAnimateHelper selfFansGroupTitleBarAnimateHelper, Fragment fragment, Ref.IntRef intRef, SelfFansGroupViewModel selfFansGroupViewModel, int i) {
        super(1);
        this.$t = i;
        this.l3 = selfFansGroupTitleBarAnimateHelper;
        this.l0 = fragment;
        this.l1 = intRef;
        this.l2 = selfFansGroupViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0400000_2(DuxPopupNotice.Builder builder, LunaOriginMusicListFragment lunaOriginMusicListFragment, FragmentActivity fragmentActivity, Track track, int i) {
        super(1);
        this.$t = i;
        this.l1 = builder;
        this.l3 = lunaOriginMusicListFragment;
        this.l0 = fragmentActivity;
        this.l2 = track;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0400000_2(View view, View view2, View view3, SettingBottomPushSwitchDialog settingBottomPushSwitchDialog, int i) {
        super(1);
        this.$t = i;
        this.l2 = view;
        this.l1 = view2;
        this.l3 = view3;
        this.l0 = settingBottomPushSwitchDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS83S0400000_2(Ref.ObjectRef objectRef, Ref.ObjectRef<DuxBasicPanel> objectRef2, Context context, FragmentManager fragmentManager, C565380Lzh c565380Lzh) {
        super(1);
        this.$t = c565380Lzh;
        this.l2 = objectRef;
        this.l0 = objectRef2;
        this.l1 = context;
        this.l3 = fragmentManager;
    }
}
