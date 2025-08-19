package kotlin.jvm.internal;

import X.C0GY1;
import X.C1318460kIz;
import X.C1331810keW;
import X.C1331960kel;
import X.C1333020kgT;
import X.C1335890kl6;
import X.C1339010kq8;
import X.C1341050ktQ;
import X.C1342130kvA;
import X.C1342550kvq;
import X.C1344010kyC;
import X.C2125108Ec;
import X.C432540Gqv;
import X.C693630R2o;
import X.InterfaceC1319840kLD;
import X.InterfaceC1330760kcp;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core.UsageStatistic;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.notification.UrgeDetailActivityV2;
import com.ss.android.ugc.aweme.o.collect.core.CollectAction;
import com.ss.android.ugc.aweme.o.collect.core.CollectViewModel;
import com.ss.android.ugc.aweme.o.collect.util.CollectEventDispatcher;
import com.ss.android.ugc.aweme.panel.DetailPanelNetworkManager;
import com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import com.ss.android.ugc.aweme.sticker.model.WelfareActivity;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.widget.StickerTitleBarWidget;
import com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity;
import com.ss.android.ugc.aweme.tools.external.ma.MAPublishComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.LongRange;
import org.json.JSONException;

/* loaded from: classes22.dex */
public class ALambdaS604S0200000_28 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS604S0200000_28(ImageView imageView, C1342550kvq c1342550kvq, int i) {
        super(2);
        this.$t = i;
        this.l0 = imageView;
        this.l1 = c1342550kvq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS604S0200000_28(CheckableImageView checkableImageView, C1342550kvq c1342550kvq, int i) {
        super(2);
        this.$t = i;
        this.l0 = checkableImageView;
        this.l1 = c1342550kvq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS604S0200000_28(CollectViewModel collectViewModel, InterfaceC1319840kLD interfaceC1319840kLD, int i) {
        super(2);
        this.$t = i;
        this.l1 = collectViewModel;
        this.l0 = interfaceC1319840kLD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS604S0200000_28(TrendsDetailFeedPanel trendsDetailFeedPanel, TrendsDetailFeedPanel trendsDetailFeedPanel2, Ref.ObjectRef<String> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l1 = trendsDetailFeedPanel;
        this.l0 = trendsDetailFeedPanel2;
    }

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
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS604S0200000_28(UsageStatistic usageStatistic, UsageStatistic usageStatistic2, C1318460kIz<Long, LongRange> c1318460kIz) {
        super(2);
        this.$t = c1318460kIz;
        this.l1 = usageStatistic;
        this.l0 = usageStatistic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS604S0200000_28(StickerPropDetailFragment stickerPropDetailFragment, Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = stickerPropDetailFragment;
        this.l0 = booleanRef;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        UsageStatistic usageStatistic = (UsageStatistic) aLambdaS604S0200000_28.l1;
        LongRange longRange = (LongRange) aLambdaS604S0200000_28.l0;
        usageStatistic.getClass();
        return Boolean.valueOf(UsageStatistic.LJII(jLongValue, jLongValue2, longRange));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        final TeenMainActivity teenMainActivity = (TeenMainActivity) aLambdaS604S0200000_28.l1;
        final Bundle bundle = (Bundle) aLambdaS604S0200000_28.l0;
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0jqj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1305640jyJ c1305640jyJ = teenMainActivity.b;
                if (c1305640jyJ != null) {
                    c1305640jyJ.LIZIZ(bundle, zBooleanValue, zBooleanValue2);
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS604S0200000_28(HalfStickerPropDetailFragment halfStickerPropDetailFragment, Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = halfStickerPropDetailFragment;
        this.l0 = booleanRef;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) it.peekContent();
        if (newFaceStickerBean != null) {
            StickerTitleBarWidget stickerTitleBarWidget = (StickerTitleBarWidget) aLambdaS604S0200000_28.l1;
            CheckableImageView checkableImageView = (CheckableImageView) aLambdaS604S0200000_28.l0;
            if (newFaceStickerBean.isFavorite) {
                if (stickerTitleBarWidget.h) {
                    i = R.drawable.__res_0x7f0826ec;
                } else {
                    i = R.drawable.__res_0x7f084238;
                }
            } else {
                i = R.drawable.__res_0x7f081725;
            }
            checkableImageView.setImageResource(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((CheckableImageView) aLambdaS604S0200000_28.l0).isEnabled()) {
            CheckableImageView checkableImageView = (CheckableImageView) aLambdaS604S0200000_28.l0;
            C1342550kvq c1342550kvq = (C1342550kvq) aLambdaS604S0200000_28.l1;
            boolean zLIZIZ = C432540Gqv.LIZIZ((C1342130kvA) it.peekContent());
            c1342550kvq.getClass();
            if (zLIZIZ) {
                i = R.drawable.__res_0x7f0826ec;
            } else {
                i = R.drawable.__res_0x7f0826ea;
            }
            checkableImageView.setActualImageResource(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) {
        boolean z;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediBooleanEvent it = (JediBooleanEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = (ImageView) aLambdaS604S0200000_28.l0;
        int i = 0;
        if (it.peekContent().booleanValue() && ((C1342550kvq) aLambdaS604S0200000_28.l1).h.LIZ) {
            z = true;
        } else {
            z = false;
        }
        imageView.setEnabled(z);
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) {
        final IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        final UrgeDetailActivityV2 urgeDetailActivityV2 = (UrgeDetailActivityV2) aLambdaS604S0200000_28.l1;
        WeakHandler weakHandler = urgeDetailActivityV2.j;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS604S0200000_28.l0;
        weakHandler.post(new Runnable() { // from class: X.0kUk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IExternalService iExternalService = loadServiceByUser;
                final UrgeDetailActivityV2 urgeDetailActivityV22 = urgeDetailActivityV2;
                final RecordConfig.Builder builder2 = builder;
                iExternalService.asyncService("UrgeDetailGoLive", new SimpleServiceLoadCallback() { // from class: X.0kcl
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        service.uiService().recordService().startRecord(urgeDetailActivityV22, builder2.build());
                    }
                });
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) {
        final IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        final UrgeDetailActivityV2 urgeDetailActivityV2 = (UrgeDetailActivityV2) aLambdaS604S0200000_28.l1;
        WeakHandler weakHandler = urgeDetailActivityV2.j;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS604S0200000_28.l0;
        weakHandler.post(new Runnable() { // from class: X.0kUl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IExternalService iExternalService = loadServiceByUser;
                final UrgeDetailActivityV2 urgeDetailActivityV22 = urgeDetailActivityV2;
                final RecordConfig.Builder builder2 = builder;
                iExternalService.asyncService("UrgeDetailGoLive", new SimpleServiceLoadCallback() { // from class: X.0kcm
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        service.uiService().recordService().startRecord(urgeDetailActivityV22, builder2.build());
                    }
                });
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) throws JSONException {
        CollectAction collectAction;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((C1341050ktQ) obj, "<unused var>");
        CollectEventDispatcher collectEventDispatcher = ((CollectViewModel) aLambdaS604S0200000_28.l1).e;
        Aweme aweme = ((InterfaceC1319840kLD) aLambdaS604S0200000_28.l0).getAweme();
        if (zBooleanValue) {
            collectAction = CollectAction.COLLECT;
        } else {
            collectAction = CollectAction.UNCOLLECT;
        }
        collectEventDispatcher.LIZIZ(aweme, collectAction);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) {
        C2125108Ec res = (C2125108Ec) obj;
        C1335890kl6 req = (C1335890kl6) obj2;
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(req, "req");
        ((TrendsDetailFeedPanel) aLambdaS604S0200000_28.l1).s4.getClass();
        DetailPanelNetworkManager.LIZJ("trends_inflow", req, res);
        ((Ref.ObjectRef) aLambdaS604S0200000_28.l0).element = "timely_schema";
        ((TrendsDetailFeedPanel) aLambdaS604S0200000_28.l1).N(res);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS604S0200000_28(MAPublishComponent mAPublishComponent, IExternalService iExternalService, int i) {
        super(2);
        this.$t = i;
        this.l1 = mAPublishComponent;
        this.l0 = iExternalService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        UsageStatistic usageStatistic = (UsageStatistic) aLambdaS604S0200000_28.l1;
        Map mapLIZ = ((C1318460kIz) aLambdaS604S0200000_28.l0).LIZ();
        usageStatistic.getClass();
        Iterator it = mapLIZ.entrySet().iterator();
        boolean z = false;
        while (true) {
            if (it.hasNext()) {
                if (UsageStatistic.LJII(jLongValue, jLongValue2, (LongRange) ((Map.Entry) it.next()).getValue())) {
                    break;
                }
            } else {
                UsageStatistic usageStatistic2 = (UsageStatistic) aLambdaS604S0200000_28.l1;
                LongRange longRange = (LongRange) ((C1318460kIz) aLambdaS604S0200000_28.l0).LIZ;
                usageStatistic2.getClass();
                if (UsageStatistic.LJII(jLongValue, jLongValue2, longRange)) {
                    break;
                }
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needRestoreCheckPoint needRestore:");
        sb.append(zBooleanValue);
        ALog.i("Tools-Client.draftCheckPoint", StringBuilderCache.release(sb));
        if (!((Boolean) obj).booleanValue() && !zBooleanValue) {
            boolean booleanExtra = ((MAPublishComponent) aLambdaS604S0200000_28.l1).getActivity().getIntent().getBooleanExtra("enter_record_from_other_platform", false);
            MAPublishComponent mAPublishComponent = (MAPublishComponent) aLambdaS604S0200000_28.l1;
            Intent intent = mAPublishComponent.getActivity().getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            mAPublishComponent.LLFZ(intent, booleanExtra);
            ((IExternalService) aLambdaS604S0200000_28.l0).publishService().showUploadRecoverIfNeed(null, false, ((MAPublishComponent) aLambdaS604S0200000_28.l1).getActivity());
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS604S0200000_28(TeenMainActivity teenMainActivity, Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l1 = teenMainActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS604S0200000_28(UsageStatistic usageStatistic, LongRange longRange, int i) {
        super(2);
        this.$t = i;
        this.l1 = usageStatistic;
        this.l0 = longRange;
    }

    /* JADX WARN: Type inference failed for: r0v49, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        WelfareActivity welfareActivity;
        InterfaceC1330760kcp interfaceC1330760kcp;
        C1331960kel c1331960kel;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediPairEvent it = (JediPairEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pairPeekContent = it.peekContent();
        int iIntValue = ((Number) pairPeekContent.getFirst()).intValue();
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) pairPeekContent.getSecond();
        StickerPropDetailFragment stickerPropDetailFragment = (StickerPropDetailFragment) aLambdaS604S0200000_28.l1;
        stickerPropDetailFragment.w = newFaceStickerBean;
        stickerPropDetailFragment.C2.setValue(newFaceStickerBean);
        ((StickerPropDetailFragment) aLambdaS604S0200000_28.l1).mViewPager.setCurrentItem(iIntValue);
        String str = null;
        if (!((Ref.BooleanRef) aLambdaS604S0200000_28.l0).element && (C0GY1.LJIIIZ(newFaceStickerBean) || C0GY1.LJIIJ(newFaceStickerBean))) {
            C1333020kgT c1333020kgT = ((StickerPropDetailFragment) aLambdaS604S0200000_28.l1).s;
            if (c1333020kgT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                c1333020kgT = null;
            }
            c1333020kgT.LJJJJL();
        }
        List<InterfaceC1330760kcp> list = ((StickerPropDetailFragment) aLambdaS604S0200000_28.l1).mFragments;
        if (list != null && !list.isEmpty() && iIntValue < ((StickerPropDetailFragment) aLambdaS604S0200000_28.l1).mFragments.size()) {
            List<InterfaceC1330760kcp> list2 = ((StickerPropDetailFragment) aLambdaS604S0200000_28.l1).mFragments;
            if (list2 != null) {
                interfaceC1330760kcp = list2.get(iIntValue);
            } else {
                interfaceC1330760kcp = null;
            }
            if ((interfaceC1330760kcp instanceof C1331960kel) && (c1331960kel = (C1331960kel) interfaceC1330760kcp) != null) {
                StickerPropDetailFragment stickerPropDetailFragment2 = (StickerPropDetailFragment) aLambdaS604S0200000_28.l1;
                c1331960kel.refresh();
                c1331960kel.f3217O = stickerPropDetailFragment2.getStickerBeanList();
                c1331960kel.P = stickerPropDetailFragment2.E;
                c1331960kel.Q = newFaceStickerBean.id;
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
        }
        View view = ((StickerPropDetailFragment) aLambdaS604S0200000_28.l1).getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yy3)) != null) {
            StickerPropDetailFragment stickerPropDetailFragment3 = (StickerPropDetailFragment) aLambdaS604S0200000_28.l1;
            C1344010kyC c1344010kyC = (C1344010kyC) stickerPropDetailFragment3.H2.getValue();
            FragmentActivity activity = stickerPropDetailFragment3.getActivity();
            NewFaceStickerBean newFaceStickerBean2 = stickerPropDetailFragment3.w;
            if (newFaceStickerBean2 != null) {
                welfareActivity = newFaceStickerBean2.welfareActivity;
            } else {
                welfareActivity = null;
            }
            c1344010kyC.LIZ(activity, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, welfareActivity);
        }
        if (((Ref.BooleanRef) aLambdaS604S0200000_28.l0).element) {
            String strValueOf = String.valueOf(iIntValue + 1);
            NewFaceStickerBean newFaceStickerBean3 = ((StickerPropDetailFragment) aLambdaS604S0200000_28.l1).w;
            if (newFaceStickerBean3 != null) {
                str = newFaceStickerBean3.effectId;
            }
            C1339010kq8.LJIIL(strValueOf, str);
        }
        ((Ref.BooleanRef) aLambdaS604S0200000_28.l0).element = true;
        ((StickerPropDetailFragment) aLambdaS604S0200000_28.l1).prepareForAILoraUgc();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v55, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS604S0200000_28 aLambdaS604S0200000_28, Object obj, Object obj2) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        WelfareActivity welfareActivity;
        InterfaceC1330760kcp interfaceC1330760kcp;
        C1331960kel c1331960kel;
        C1331810keW c1331810keW;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediPairEvent it = (JediPairEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pairPeekContent = it.peekContent();
        int iIntValue = ((Number) pairPeekContent.getFirst()).intValue();
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) pairPeekContent.getSecond();
        HalfStickerPropDetailFragment halfStickerPropDetailFragment = (HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1;
        halfStickerPropDetailFragment.mCurStickerBean = newFaceStickerBean;
        halfStickerPropDetailFragment.getCurrentSticker().setValue(newFaceStickerBean);
        ViewPager viewPager = ((HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1).mViewPager;
        if (viewPager != null) {
            viewPager.setCurrentItem(iIntValue);
            String str = null;
            if (!((Ref.BooleanRef) aLambdaS604S0200000_28.l0).element && (C0GY1.LJIIIZ(newFaceStickerBean) || C0GY1.LJIIJ(newFaceStickerBean))) {
                C1333020kgT c1333020kgT = ((HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1).mPresenter;
                if (c1333020kgT == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                    c1333020kgT = null;
                }
                c1333020kgT.LJJJJL();
            }
            List<InterfaceC1330760kcp> list = ((HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1).mFragments;
            boolean z = false;
            if (list != null && !list.isEmpty() && iIntValue < ((HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1).mFragments.size()) {
                List<InterfaceC1330760kcp> list2 = ((HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1).mFragments;
                if (list2 != null) {
                    interfaceC1330760kcp = list2.get(iIntValue);
                } else {
                    interfaceC1330760kcp = null;
                }
                if ((interfaceC1330760kcp instanceof C1331960kel) && (c1331960kel = (C1331960kel) interfaceC1330760kcp) != null) {
                    HalfStickerPropDetailFragment halfStickerPropDetailFragment2 = (HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1;
                    c1331960kel.refresh();
                    c1331960kel.f3217O = halfStickerPropDetailFragment2.getStickerBeanList();
                    c1331960kel.P = halfStickerPropDetailFragment2.getAwemeId();
                    c1331960kel.Q = newFaceStickerBean.id;
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    BaseListPresenter baseListPresenter = c1331960kel.g;
                    if ((baseListPresenter instanceof C1331810keW) && (c1331810keW = (C1331810keW) baseListPresenter) != null) {
                        NewFaceStickerListBean newFaceStickerListBean = halfStickerPropDetailFragment2.mStickerList;
                        if (newFaceStickerListBean != null && newFaceStickerListBean.mStickers != null) {
                            Intrinsics.checkNotNull(newFaceStickerListBean);
                            Intrinsics.checkNotNull(newFaceStickerListBean.mStickers);
                            if (!r0.isEmpty()) {
                                z = true;
                            }
                        }
                        c1331810keW.LJJJJZI(z);
                    }
                }
            }
            View view = ((HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1).getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yy3)) != null) {
                HalfStickerPropDetailFragment halfStickerPropDetailFragment3 = (HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1;
                C1344010kyC welfareBubbleHelper = halfStickerPropDetailFragment3.getWelfareBubbleHelper();
                FragmentActivity activity = halfStickerPropDetailFragment3.getActivity();
                NewFaceStickerBean newFaceStickerBean2 = halfStickerPropDetailFragment3.mCurStickerBean;
                if (newFaceStickerBean2 != null) {
                    welfareActivity = newFaceStickerBean2.welfareActivity;
                } else {
                    welfareActivity = null;
                }
                welfareBubbleHelper.LIZ(activity, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, welfareActivity);
            }
            if (((Ref.BooleanRef) aLambdaS604S0200000_28.l0).element) {
                String strValueOf = String.valueOf(iIntValue + 1);
                NewFaceStickerBean newFaceStickerBean3 = ((HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1).mCurStickerBean;
                if (newFaceStickerBean3 != null) {
                    str = newFaceStickerBean3.effectId;
                }
                C1339010kq8.LJIIL(strValueOf, str);
            }
            ((Ref.BooleanRef) aLambdaS604S0200000_28.l0).element = true;
            ((HalfStickerPropDetailFragment) aLambdaS604S0200000_28.l1).prepareForAILoraUgc();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS604S0200000_28(StickerTitleBarWidget stickerTitleBarWidget, CheckableImageView checkableImageView, int i) {
        super(2);
        this.$t = i;
        this.l1 = stickerTitleBarWidget;
        this.l0 = checkableImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS604S0200000_28(UrgeDetailActivityV2 urgeDetailActivityV2, RecordConfig.Builder builder, int i) {
        super(2);
        this.$t = i;
        this.l1 = urgeDetailActivityV2;
        this.l0 = builder;
    }
}
