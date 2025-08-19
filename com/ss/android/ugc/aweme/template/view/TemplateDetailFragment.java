package com.ss.android.ugc.aweme.template.view;

import X.C087P;
import X.C0G2C;
import X.C0G80;
import X.C0RK7;
import X.C1154904Wy;
import X.C1342210kvI;
import X.C1342610kvw;
import X.C1342630kvy;
import X.C1344100kyL;
import X.C2244551CmQ;
import X.C423220Gbt;
import X.InterfaceC1342740kw9;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS415S0100000_28;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.movie.api.MovieDetailAPi;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TemplateDetailFragment extends AmeBaseFragment implements InterfaceC1342740kw9 {
    public C1342630kvy A;
    public C1342210kvI B;
    public boolean C;
    public boolean D;
    public int F;
    public long G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public String f13017J;
    public String K;
    public String L;
    public Integer M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f13018O;
    public String P;
    public String P0;
    public int Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public String V;
    public long V0;
    public String W;

    /* renamed from: Y, reason: collision with root package name */
    public InteractStickerStruct f13020Y;
    public String b1;
    public View c;
    public DuxTextView d;
    public DuxTextView e;
    public RemoteImageView f;
    public ViewGroup g;
    public ViewGroup h;
    public ImageView j;
    public DuxTextView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f13021m;
    public RecyclerView n;
    public View o;
    public View p;
    public View q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f13022t;
    public ISimPlayer u;
    public DmtStatusView v;
    public View w;
    public DoubleColorBallAnimationView x;
    public DoubleColorBallAnimationView y;
    public final MutableLiveData<CommonUiState> z = new MutableLiveData<>();
    public boolean E = true;

    /* renamed from: X, reason: collision with root package name */
    public String f13019X = "";
    public final LogPbBean Z = new LogPbBean();
    public String H0 = "";
    public String L0 = "";

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/template/view/TemplateDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TemplateDetailFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ISimPlayer iSimPlayer = this.u;
        if (iSimPlayer != null) {
            iSimPlayer.release();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ISimPlayer iSimPlayer = this.u;
        if (iSimPlayer != null) {
            iSimPlayer.pause();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        ISimPlayer iSimPlayer;
        super.onResume();
        if (this.C && (iSimPlayer = this.u) != null) {
            iSimPlayer.resume();
        }
    }

    public final String getEnterDetailMethod() {
        String stringExtra;
        Intent intent;
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("shoot_enter_mv_detail_method");
        } else {
            stringExtra = null;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            if (stringExtra == null) {
                return "";
            }
            return stringExtra;
        }
        if (!Intrinsics.areEqual("mv_anchor_page", this.T)) {
            return "";
        }
        return "anchor";
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fetchData() {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.view.TemplateDetailFragment.fetchData():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vV() {
        /*
            Method dump skipped, instructions count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.view.TemplateDetailFragment.vV():void");
    }

    public static String uV(int i) {
        String str = new SimpleDateFormat("mm:ss", Locale.getDefault()).format(new Date(((int) Math.rint(i / 1000.0d)) * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean zV(com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem r3) {
        /*
            java.lang.String r2 = r3.getExtra()
            if (r2 == 0) goto L33
            long r0 = r3.getId()
            java.util.List r1 = X.C1344100kyL.LJ(r0, r2)
            if (r1 == 0) goto L1e
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L1e
        L1a:
            r0 = 1
        L1b:
            r0 = r0 ^ 1
            return r0
        L1e:
            long r0 = r3.getId()
            java.util.List r1 = X.C1344100kyL.LIZLLL(r0, r2)
            if (r1 == 0) goto L33
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L33
            goto L1a
        L33:
            r0 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.view.TemplateDetailFragment.zV(com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem):boolean");
    }

    @Override // X.InterfaceC1342740kw9
    public final void Ce(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isViewValid()) {
            ToolsLogUtil.i(C0RK7.LIZIZ, "TemplateDetailFragment", "onLoadDetailFailed,view is not valid");
            return;
        }
        if (this.E) {
            this.E = false;
            this.M = 14;
            fetchData();
            return;
        }
        this.z.setValue(CommonUiState.ERROR);
        DmtStatusView dmtStatusView = this.v;
        DmtStatusView dmtStatusView2 = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.reset(false);
        DmtStatusView dmtStatusView3 = this.v;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView2 = dmtStatusView3;
        }
        dmtStatusView2.showError(false);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.G;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadDetailFailed show error,");
        sb.append(e.getMessage());
        xV(false, false, jCurrentTimeMillis, StringBuilderCache.release(sb), -1, -1);
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onLoadDetailFailed, ");
        sb2.append(e.getMessage());
        ToolsLogUtil.i(c0rk7, "TemplateDetailFragment", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03b5  */
    /* JADX WARN: Type inference failed for: r3v35, types: [X.054R] */
    @Override // X.InterfaceC1342740kw9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MU0(X.C1342210kvI r20) {
        /*
            Method dump skipped, instructions count: 1096
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.view.TemplateDetailFragment.MU0(X.0kvI):void");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0kvy, X.1CmQ] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (TextUtils.isEmpty(this.f13017J)) {
            ToolsLogUtil.i(C0RK7.LIZIZ, "TemplateDetailFragment", "onViewCreated,mvId is empty");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        ?? r0 = new C2244551CmQ<C0G80<C1342210kvI>, InterfaceC1342740kw9>() { // from class: X.0kvy
            {
                bindModel(new C0G80<C1342210kvI>() { // from class: X.0kvz
                    @Override // X.C0G80
                    public final boolean checkParams(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        return true;
                    }

                    @Override // X.C0G80
                    public final boolean sendRequest(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (!super.sendRequest(params)) {
                            return false;
                        }
                        C1342630kvy c1342630kvy = this.a;
                        WeakHandler mHandler = this.mHandler;
                        Intrinsics.checkNotNullExpressionValue(mHandler, "mHandler");
                        Object obj = params[1];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        final String str = (String) obj;
                        Object obj2 = params[2];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                        final String str2 = (String) obj2;
                        final String str3 = (String) params[3];
                        Object obj3 = params[4];
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                        final int iIntValue = ((Integer) obj3).intValue();
                        Object obj4 = params[5];
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                        final String str4 = (String) obj4;
                        Object obj5 = params[6];
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                        final String str5 = (String) obj5;
                        c1342630kvy.getClass();
                        if (!C10W6.LJIIIZ()) {
                            C1008460cEz.LIZIZ().LIZ(mHandler, new ACallableS415S0100000_28((Function0) new Function0<C1342210kvI>() { // from class: com.ss.android.ugc.aweme.template.presenter.TemplateDetailPresenter$fetchData$callable$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ C1342210kvI invoke() throws ExecutionException, InterruptedException {
                                    C423220Gbt c423220Gbt;
                                    String extra;
                                    String str6 = MovieDetailAPi.LIZ;
                                    Object obj6 = C0G2C.LIZ(iIntValue, str, str2, str3, str4, str5).toFuture().get();
                                    Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                                    C087P c087p = (C087P) obj6;
                                    Intrinsics.checkNotNullParameter(c087p, "<this>");
                                    ArrayList<C423220Gbt> arrayListLIZLLL = c087p.LIZLLL();
                                    List<C1154904Wy> listLJFF = null;
                                    if (arrayListLIZLLL == null || (c423220Gbt = arrayListLIZLLL.get(0)) == null) {
                                        return null;
                                    }
                                    C1342210kvI c1342210kvI = new C1342210kvI();
                                    c1342210kvI.LIZ = c423220Gbt.LIZ();
                                    c1342210kvI.LIZIZ = Long.valueOf(c423220Gbt.LIZJ());
                                    TemplateResponseItem templateResponseItemLIZ = c423220Gbt.LIZ();
                                    if (templateResponseItemLIZ != null && (extra = templateResponseItemLIZ.getExtra()) != null) {
                                        listLJFF = C1344100kyL.LJFF(c423220Gbt.LIZLLL(), extra);
                                    }
                                    c1342210kvI.LIZJ = listLJFF;
                                    c1342210kvI.LIZLLL = c087p.LIZ();
                                    c1342210kvI.LJ = c087p.LIZIZ();
                                    return c1342210kvI;
                                }
                            }, 25), 0);
                        }
                        return true;
                    }
                });
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                T t2;
                K k = this.mView;
                if (k != 0 && (t2 = this.mModel) != 0) {
                    Object data = t2.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                    ((InterfaceC1342740kw9) k).MU0((C1342210kvI) data);
                }
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                K k = this.mView;
                if (k != 0) {
                    ((InterfaceC1342740kw9) k).Ce(e);
                }
            }
        };
        this.A = r0;
        r0.LJJ(this);
        DmtStatusView dmtStatusView = this.v;
        DmtStatusView dmtStatusView2 = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4199));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context2);
        builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder2.title(R.string.__res_0x7f114dca);
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.LJI(dmtDefaultStatusBuild2);
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView3 = this.v;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView2 = dmtStatusView3;
        }
        dmtStatusView2.setForceDarkTheme(Boolean.TRUE);
        fetchData();
        ToolsLogUtil.i(C0RK7.LIZIZ, "TemplateDetailFragment", "start fetch data");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x031d  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r19, android.view.ViewGroup r20, android.os.Bundle r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.view.TemplateDetailFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    public final void wV(final String str, final String str2, final String str3, final String str4) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.template.view.TemplateDetailFragment$launchPreset$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                IPixelPlasticService iPixelPlasticServicePixelPlasticService = execute.pixelPlasticService();
                FragmentActivity activity2 = this.this$0.getActivity();
                Intrinsics.checkNotNull(activity2);
                String str5 = str2;
                String str6 = str3;
                String str7 = str;
                PixelPlasticEnterFrom.PageAnchor pageAnchor = PixelPlasticEnterFrom.PageAnchor.INSTANCE;
                String name = pageAnchor.getName();
                PixelPlasticPerformanceMob pixelPlasticPerformanceMob = new PixelPlasticPerformanceMob(jCurrentTimeMillis, 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L);
                PixelPlasticExtra pixelPlasticExtra = new PixelPlasticExtra(str4, this.this$0.getEnterDetailMethod(), null);
                TemplateDetailFragment templateDetailFragment = this.this$0;
                IPixelPlasticService.DefaultImpls.launchToAlbum$default(iPixelPlasticServicePixelPlasticService, activity2, str5, false, new PixelPlasticContextModel(str6, str7, name, pageAnchor, "mv_page", "single_detail", pixelPlasticPerformanceMob, pixelPlasticExtra, pageAnchor, null, null, null, null, templateDetailFragment.Q, templateDetailFragment.R), null, false, 0, null, null, 496, null);
                return Unit.INSTANCE;
            }
        });
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch preset album, mvId=");
        sb.append(this.f13017J);
        sb.append(",mvType =");
        sb.append(this.M);
        sb.append(",shootWay=");
        sb.append(str3);
        sb.append(",mvSource=");
        sb.append(this.W);
        sb.append(",enterFrom=");
        sb.append(this.T);
        sb.append(",mvLokiId=");
        sb.append(this.K);
        ToolsLogUtil.i(c0rk7, "TemplateDetailFragment", StringBuilderCache.release(sb));
    }

    public final void xV(boolean z, boolean z2, long j, String str, Integer num, Integer num2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", this.V);
        String str2 = this.T;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        String str4 = this.f13017J;
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_id", str4);
        eventMapBuilderNewBuilder.appendParam("mv_loki_id", this.K);
        Object obj = this.M;
        if (obj == null) {
            obj = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_type", obj);
        String str5 = this.W;
        if (str5 != null) {
            str3 = str5;
        }
        eventMapBuilderNewBuilder.appendParam("mv_source", str3);
        eventMapBuilderNewBuilder.appendParam("event_status", !z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("success", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("retry_times", this.F);
        eventMapBuilderNewBuilder.appendParam("mv_detail_type", "single_detail");
        eventMapBuilderNewBuilder.appendParam("status_code", num);
        eventMapBuilderNewBuilder.appendParam("log_id", this.H0);
        eventMapBuilderNewBuilder.appendParam("error_code", num2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1342610kvw.LIZ("tools_enter_mv_detail_performance", mapBuilder);
    }
}
