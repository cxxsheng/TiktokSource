package kotlin.jvm.internal;

import X.AbstractC2251971CyO;
import X.C0HDD;
import X.C0W1G;
import X.C143R;
import X.C1464905hc;
import X.C15IU;
import X.C17PL;
import X.C1D95;
import X.C2251991CyQ;
import X.C2262481DaF;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.invited.DirectInviteCellUI;
import com.ss.android.ugc.aweme.im.feedguide.mob.MobTriggerMode;
import com.ss.android.ugc.aweme.im.quickshare.logic.FeedShareGuideBtnType12Logic;
import com.ss.android.ugc.aweme.im.quickshare.logic.FeedShareGuideBtnType7Logic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabPreloadOptComponent;
import com.ss.android.ugc.aweme.profile.tab3.FireFoxFavoriteTabForAwemes;
import com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.ss.android.ugc.flow.impl.FlowBizServiceImpl;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public class ALambdaS623S0200000_48 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS623S0200000_48(Ref.BooleanRef booleanRef, FireFoxFavoriteTabForAwemes fireFoxFavoriteTabForAwemes, int i) {
        super(2);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = fireFoxFavoriteTabForAwemes;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS623S0200000_48(FlowBizServiceImpl flowBizServiceImpl, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = flowBizServiceImpl;
        this.l0 = context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS623S0200000_48 aLambdaS623S0200000_48, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ((DirectInviteCellUI) aLambdaS623S0200000_48.l1).clickEnterRoom(it, (DirectInviteContent) aLambdaS623S0200000_48.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS623S0200000_48(FeedShareGuideBtnType12Logic feedShareGuideBtnType12Logic, VideoItemParams videoItemParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = feedShareGuideBtnType12Logic;
        this.l0 = videoItemParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS623S0200000_48 aLambdaS623S0200000_48, Object obj, Object obj2) {
        String source = (String) obj;
        MobTriggerMode mob = (MobTriggerMode) obj2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mob, "mob");
        FeedShareGuideBtnType12Logic feedShareGuideBtnType12Logic = (FeedShareGuideBtnType12Logic) aLambdaS623S0200000_48.l1;
        feedShareGuideBtnType12Logic.LJI = mob;
        C1D95.LJIIIZ(feedShareGuideBtnType12Logic, source, null, new ALambdaS573S0200000_48((VideoItemParams) aLambdaS623S0200000_48.l0, feedShareGuideBtnType12Logic, 28), 6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS623S0200000_48 aLambdaS623S0200000_48, Object obj, Object obj2) {
        String source = (String) obj;
        MobTriggerMode mob = (MobTriggerMode) obj2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mob, "mob");
        FeedShareGuideBtnType7Logic feedShareGuideBtnType7Logic = (FeedShareGuideBtnType7Logic) aLambdaS623S0200000_48.l1;
        feedShareGuideBtnType7Logic.LJ = mob;
        C1D95.LJIIIZ(feedShareGuideBtnType7Logic, source, null, new ALambdaS879S0100000_48((VideoItemParams) aLambdaS623S0200000_48.l0, 205), 6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS623S0200000_48 aLambdaS623S0200000_48, Object obj, Object obj2) {
        RecyclerView recyclerView = (RecyclerView) obj;
        PostAwemeAdapter awemeAdapter = (PostAwemeAdapter) obj2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(awemeAdapter, "awemeAdapter");
        ((PostTabPreloadOptComponent) aLambdaS623S0200000_48.l1).f = C143R.LIZ(recyclerView, awemeAdapter, ((Ref.IntRef) aLambdaS623S0200000_48.l0).element);
        awemeAdapter.b2 = ((PostTabPreloadOptComponent) aLambdaS623S0200000_48.l1).f;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS623S0200000_48 aLambdaS623S0200000_48, Object obj, Object obj2) {
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((C2262481DaF) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(e, "e");
        ((Ref.BooleanRef) aLambdaS623S0200000_48.l0).element = true;
        ((FireFoxFavoriteTabForAwemes) aLambdaS623S0200000_48.l1).LJIILLIIL().LJII = e;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS623S0200000_48 aLambdaS623S0200000_48, Object obj, Object obj2) {
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((C2262481DaF) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(e, "e");
        ((Ref.BooleanRef) aLambdaS623S0200000_48.l0).element = true;
        ((FireFoxFavoriteTabForAwemes) aLambdaS623S0200000_48.l1).LJIILLIIL().LJI = e;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS623S0200000_48 aLambdaS623S0200000_48, Object obj, Object obj2) {
        final BaseCellModel.ClickActionModel actionModel = (BaseCellModel.ClickActionModel) obj;
        final int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(actionModel, "actionModel");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final boolean zIsFlowPluginReady = ((FlowBizServiceImpl) aLambdaS623S0200000_48.l1).isFlowPluginReady();
        final FlowBizServiceImpl flowBizServiceImpl = (FlowBizServiceImpl) aLambdaS623S0200000_48.l1;
        flowBizServiceImpl.LJIILL((Context) aLambdaS623S0200000_48.l0, new Function0<Unit>() { // from class: com.ss.android.ugc.flow.impl.FlowBizServiceImpl$fakeLoad$flowLocalSession$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final FlowBizServiceImpl flowBizServiceImpl2 = flowBizServiceImpl;
                final BaseCellModel.ClickActionModel clickActionModel = actionModel;
                final int i = iIntValue;
                final long j = jElapsedRealtime;
                final boolean z = zIsFlowPluginReady;
                IFlowBizService.DefaultImpls.doFlowInit$default(flowBizServiceImpl2, "loadOnDemand#fakeLoad", false, false, new Function2<IFlowPluginService, Bundle, Unit>() { // from class: com.ss.android.ugc.flow.impl.FlowBizServiceImpl$fakeLoad$flowLocalSession$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(IFlowPluginService iFlowPluginService, Bundle bundle) {
                        Bundle bundle2 = bundle;
                        Intrinsics.checkNotNullParameter(iFlowPluginService, "<unused var>");
                        BaseCellModel.ClickActionModel actionModel2 = clickActionModel;
                        int i2 = i;
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        long j2 = j;
                        boolean z2 = z;
                        bundle2.putLong("click_douyin_entrance_timestamp", j2);
                        bundle2.putBoolean("is_plugin_ready_when_click", z2);
                        Intrinsics.checkNotNullParameter(actionModel2, "actionModel");
                        if ((i2 == 1 || i2 == 2) && actionModel2.getContext() != null) {
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "//flow/chat");
                            Bundle bundle3 = new Bundle();
                            bundle3.putString("argPreviousPage", "homepage_message");
                            bundle3.putString("previous_page", "homepage_message");
                            bundle3.putLong("enter_session", System.currentTimeMillis());
                            bundle3.putLong("douyin_entrance_click_start_timestamp", SystemClock.elapsedRealtime());
                            bundle3.putAll(bundle2);
                            bundle3.putString("enter_method", "message");
                            bundle3.putString("enter_chat_method", "message");
                            bundle3.putBoolean("clear_aweme_local_message", true);
                            smartRouteBuildRoute.withParam(bundle3);
                            smartRouteBuildRoute.open();
                        }
                        flowBizServiceImpl2.LIZJ = CollectionsKt__CollectionsKt.emptyList();
                        return Unit.INSTANCE;
                    }
                }, 6, null);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS623S0200000_48(DirectInviteCellUI directInviteCellUI, DirectInviteContent directInviteContent, int i) {
        super(2);
        this.$t = i;
        this.l1 = directInviteCellUI;
        this.l0 = directInviteContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS623S0200000_48(FeedShareGuideBtnType7Logic feedShareGuideBtnType7Logic, VideoItemParams videoItemParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = feedShareGuideBtnType7Logic;
        this.l0 = videoItemParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS623S0200000_48 aLambdaS623S0200000_48, Object obj, Object obj2) {
        LifecycleOwner lifecycleOwner;
        View view = (View) obj;
        SettingBottomPushSwitchDialog dialog = (SettingBottomPushSwitchDialog) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        AbstractC2251971CyO abstractC2251971CyO = (AbstractC2251971CyO) aLambdaS623S0200000_48.l1;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        abstractC2251971CyO.getClass();
        if (C0HDD.LIZJ(context)) {
            if (dialog.isChecked(view)) {
                AbstractC2251971CyO abstractC2251971CyO2 = (AbstractC2251971CyO) aLambdaS623S0200000_48.l1;
                Context context2 = (Context) aLambdaS623S0200000_48.l0;
                abstractC2251971CyO2.getClass();
                FragmentActivity fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context2);
                if (fragmentActivityAsFragmentActivity != null) {
                    String string = context2.getString(R.string.__res_0x7f117b6a);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C1464905hc c1464905hc = new C1464905hc(string);
                    c1464905hc.LIZIZ = context2.getString(R.string.__res_0x7f117f98);
                    c1464905hc.LIZLLL = 0;
                    c1464905hc.LJIIJJI = string;
                    c1464905hc.LIZJ(R.drawable.__res_0x7f085858);
                    c1464905hc.LJIIIZ = true;
                    c1464905hc.LJII = AFLambdaS401S0000000_42.get$arr$(43);
                    c1464905hc.LJI = new ALambdaS932S0100000_48(abstractC2251971CyO2, 155);
                    C0W1G c0w1gLIZ = c1464905hc.LIZ();
                    C2251991CyQ c2251991CyQLJ = abstractC2251971CyO2.LJ("im_voip_push");
                    if ((c0w1gLIZ instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) c0w1gLIZ) != null) {
                        c2251991CyQLJ.LJ.observe(lifecycleOwner, new C17PL(new ALambdaS520S0200000_48(c0w1gLIZ, c2251991CyQLJ, 42)));
                    }
                    FragmentManager supportFragmentManager = fragmentActivityAsFragmentActivity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    c0w1gLIZ.showDialog(supportFragmentManager, "tag_voice_call_dialog");
                }
            } else {
                ((AbstractC2251971CyO) aLambdaS623S0200000_48.l1).LIZ("im_voip_push", true);
            }
        } else {
            C15IU.LJ(context, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS623S0200000_48(PostTabPreloadOptComponent postTabPreloadOptComponent, Ref.IntRef intRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = postTabPreloadOptComponent;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS623S0200000_48(AbstractC2251971CyO abstractC2251971CyO, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = abstractC2251971CyO;
        this.l0 = context;
    }
}
