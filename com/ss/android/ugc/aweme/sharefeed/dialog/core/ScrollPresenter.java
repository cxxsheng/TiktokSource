package com.ss.android.ugc.aweme.sharefeed.dialog.core;

import X.AbstractC1069060doj;
import X.AbstractC1069140dor;
import X.AbstractC1088120eJT;
import X.C1036050cxU;
import X.C1067890dmq;
import X.C1081060e85;
import X.C1081130e8C;
import X.C1081400e8d;
import X.C512010Jvo;
import X.C527900KgL;
import X.HandlerC657102ac;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareInputEmoticonExp;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class ScrollPresenter extends QPresenter {
    public final SharePackage a;
    public LinearLayoutManager c;
    public List<QUIModule> b = new ArrayList();
    public final Set<String> d = new LinkedHashSet();

    public void T(SharePanelModel model, C1081130e8C qModel, RecyclerView recycleView) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
    }

    public void V(RecyclerView recycleView) {
        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
    }

    public ScrollPresenter(SharePackage sharePackage) {
        this.a = sharePackage;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        DialogFragment dialogFragment;
        SocialIMViewModel socialIMViewModel;
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        final SharePanelModel sharePanelModel = (SharePanelModel) qModel;
        QModel qModel2 = (QModel) ((LinkedHashMap) sharePanelModel.j).get(this);
        if (!(qModel2 instanceof C1081130e8C)) {
            return;
        }
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.sr_);
        if (ImShareInputEmoticonExp.LIZ() && recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        Intrinsics.checkNotNull(recyclerView);
        V(recyclerView);
        C1081130e8C c1081130e8C = (C1081130e8C) qModel2;
        C1067890dmq.LIZ(recyclerView, c1081130e8C.r, getQContext().context());
        if (this.b.isEmpty()) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Uga
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    recyclerView.setVisibility(8);
                }
            });
        }
        C1036050cxU c1036050cxU = new C1036050cxU(this.b, getQContext().context(), sharePanelModel);
        this.c = new LinearLayoutManager(getQContext().context(), 0, false);
        final ALambdaS549S0200000_24 aLambdaS549S0200000_24 = new ALambdaS549S0200000_24(this, sharePanelModel, 97);
        final int iLIZ = C527900KgL.LIZ(0, 1000000);
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.02ac
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == iLIZ) {
                        aLambdaS549S0200000_24.invoke();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ScrollPresenter_initRecyclerViewAndFilterVisible_handler");
        final HandlerC657102ac handlerC657102ac = (HandlerC657102ac) transmitHandler;
        handlerC657102ac.sendMessageDelayed(Message.obtain(handlerC657102ac, iLIZ), 300L);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        recyclerView.setLayoutManager(this.c);
        recyclerView.setAdapter(c1036050cxU);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0e87
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                C1081060e85 c1081060e85;
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                if (QmiHandler.hasMessages2(handlerC657102ac, iLIZ)) {
                    QmiHandler.removeMessages2(handlerC657102ac, iLIZ);
                    aLambdaS549S0200000_24.invoke();
                }
                this.U(i, sharePanelModel, false);
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (!booleanRef2.element) {
                    booleanRef2.element = true;
                    AbstractC1069060doj abstractC1069060doj = sharePanelModel.l;
                    if (abstractC1069060doj != null && (c1081060e85 = (C1081060e85) abstractC1069060doj.LIZJ(C1081060e85.class, abstractC1069060doj.LIZLLL)) != null && (mutableLiveData = c1081060e85.f) != null) {
                        mutableLiveData.postValue(Boolean.TRUE);
                    }
                }
            }
        });
        T(sharePanelModel, c1081130e8C, recyclerView);
        sharePanelModel.LJIIJJI().LIZ();
        AbstractC1069060doj abstractC1069060doj = sharePanelModel.l;
        if (abstractC1069060doj != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null && (socialIMViewModel = (SocialIMViewModel) abstractC1069060doj.LIZJ(SocialIMViewModel.class, null)) != null) {
            socialIMViewModel.e.observe(dialogFragment, new C512010Jvo(new ALambdaS908S0100000_24(sharePanelModel, 636)));
            ((LiveData) socialIMViewModel.f.getValue()).observe(dialogFragment, new C512010Jvo(new ALambdaS908S0100000_24(sharePanelModel, 637)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015 A[PHI: r4
      0x0015: PHI (r4v6 java.lang.String) = (r4v0 java.lang.String), (r4v7 java.lang.String) binds: [B:9:0x0013, B:7:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[PHI: r4
      0x0023: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String), (r4v6 java.lang.String) binds: [B:9:0x0013, B:11:0x0019, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0026 A[PHI: r2 r4
      0x0026: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:15:0x0024, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r4v5 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:15:0x0024, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0034 A[PHI: r2 r4
      0x0034: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String), (r2v4 java.lang.String) binds: [B:15:0x0024, B:17:0x002a, B:19:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v5 java.lang.String), (r4v5 java.lang.String) binds: [B:15:0x0024, B:17:0x002a, B:19:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0037 A[PHI: r2 r4 r5
      0x0037: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:21:0x0035, B:19:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r4v4 java.lang.String) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:21:0x0035, B:19:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:21:0x0035, B:19:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(com.ss.android.ugc.aweme.sharer.ui.SharePackage r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r6 = ""
            if (r9 == 0) goto L12
            android.os.Bundle r1 = r9.getExtras()
            if (r1 == 0) goto L12
            java.lang.String r0 = "schema_type"
            java.lang.String r4 = r1.getString(r0)
            if (r4 != 0) goto L15
        L12:
            r4 = r6
            if (r9 == 0) goto L23
        L15:
            android.os.Bundle r1 = r9.getExtras()
            if (r1 == 0) goto L23
            java.lang.String r0 = "panel_name"
            java.lang.String r2 = r1.getString(r0)
            if (r2 != 0) goto L26
        L23:
            r2 = r6
            if (r9 == 0) goto L34
        L26:
            android.os.Bundle r1 = r9.getExtras()
            if (r1 == 0) goto L34
            java.lang.String r0 = "enter_from"
            java.lang.String r5 = r1.getString(r0)
            if (r5 != 0) goto L37
        L34:
            r5 = r6
            if (r9 == 0) goto L3e
        L37:
            java.lang.String r0 = r9.getIdentifier()
            if (r0 == 0) goto L3e
            r6 = r0
        L3e:
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r8.a
            if (r0 == 0) goto L53
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L53
            java.lang.String r0 = "is_land"
            boolean r7 = r1.getBoolean(r0)
        L4e:
            r3 = r10
            com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper.LJFF(r2, r3, r4, r5, r6, r7)
            return
        L53:
            r7 = 0
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter.W(com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.lang.String):void");
    }

    public final void U(int i, final SharePanelModel sharePanelModel, final boolean z) {
        int iFindLastVisibleItemPosition;
        final AbstractC1088120eJT abstractC1088120eJT;
        Intrinsics.checkNotNullParameter(sharePanelModel, "sharePanelModel");
        List<QUIModule> list = this.b;
        if (list != null && !list.isEmpty()) {
            LinearLayoutManager linearLayoutManager = this.c;
            int iFindFirstVisibleItemPosition = -1;
            if (linearLayoutManager != null) {
                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            } else {
                iFindLastVisibleItemPosition = -1;
            }
            LinearLayoutManager linearLayoutManager2 = this.c;
            if (linearLayoutManager2 != null) {
                iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition();
            }
            if (iFindLastVisibleItemPosition < 0 || iFindFirstVisibleItemPosition < 0 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            while (true) {
                QIPresenter qIPresenterPresenter = this.b.get(iFindFirstVisibleItemPosition).presenter();
                if (qIPresenterPresenter instanceof AbstractC1088120eJT) {
                    abstractC1088120eJT = (AbstractC1088120eJT) qIPresenterPresenter;
                    if (abstractC1088120eJT != null) {
                        abstractC1088120eJT.V(i);
                    }
                } else {
                    abstractC1088120eJT = null;
                }
                GifImageSpanUtilsKt.tryCatch(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter$filterVisible$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String string;
                        AbstractC1069140dor abstractC1069140dorZ;
                        Bundle extras;
                        C1081060e85 c1081060e85;
                        AbstractC1069060doj abstractC1069060doj = sharePanelModel.l;
                        if (abstractC1069060doj != null && (c1081060e85 = (C1081060e85) abstractC1069060doj.LIZJ(C1081060e85.class, abstractC1069060doj.LIZLLL)) != null) {
                            AbstractC1088120eJT abstractC1088120eJT2 = abstractC1088120eJT;
                            if (abstractC1088120eJT2 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("setVisibleActions model key ");
                                sb.append(abstractC1088120eJT2.Y().getValue());
                                sb.append(' ');
                                CrashlyticsWrapper.log("ShareDialogViewModel", StringBuilderCache.release(sb));
                                if (!((ArrayList) c1081060e85.g).contains(abstractC1088120eJT2.Y().getValue()) && abstractC1088120eJT2.Y() != ChannelKey.IMFriend) {
                                    ((ArrayList) c1081060e85.g).add(abstractC1088120eJT2.Y().getValue());
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("setVisibleActions visible action list size ");
                            sb2.append(((ArrayList) c1081060e85.g).size());
                            sb2.append(" visible im list ");
                            sb2.append(((ArrayList) c1081060e85.h).size());
                            CrashlyticsWrapper.log("ShareDialogViewModel", StringBuilderCache.release(sb2));
                        }
                        ScrollPresenter scrollPresenter = this;
                        SharePackage sharePackage = scrollPresenter.a;
                        if (sharePackage != null) {
                            AbstractC1088120eJT abstractC1088120eJT3 = abstractC1088120eJT;
                            if (abstractC1088120eJT3 != null) {
                                String value = abstractC1088120eJT3.Z().LJIIJ().getValue();
                                if (scrollPresenter.d.add(value)) {
                                    scrollPresenter.W(sharePackage, value);
                                }
                            }
                        } else {
                            AbstractC1088120eJT abstractC1088120eJT4 = abstractC1088120eJT;
                            boolean z2 = z;
                            if (abstractC1088120eJT4 != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("reportShareChannelShow presenter.model.key ");
                                sb3.append(abstractC1088120eJT4.Z().LJIIJ().getValue());
                                sb3.append(' ');
                                CrashlyticsWrapper.log("ScrollPanelModel", StringBuilderCache.release(sb3));
                                if (scrollPresenter.d.add(abstractC1088120eJT4.Y().getValue())) {
                                    scrollPresenter.W(C1081400e8d.LIZLLL(abstractC1088120eJT4.Z()), abstractC1088120eJT4.Y().getValue());
                                    Bundle extras2 = C1081400e8d.LIZLLL(abstractC1088120eJT4.Z()).getExtras();
                                    Aweme awemeLIZIZ = null;
                                    if (extras2 != null) {
                                        string = extras2.getString(ExtraKey.enterFrom.getValue(), "");
                                    } else {
                                        string = null;
                                    }
                                    AbstractC1069140dor abstractC1069140dorZ2 = abstractC1088120eJT4.Z();
                                    if (abstractC1069140dorZ2 != null) {
                                        awemeLIZIZ = C1081400e8d.LIZIZ(abstractC1069140dorZ2);
                                    }
                                    AwemeShareMobHelper.LJ(awemeLIZIZ, string, abstractC1088120eJT4.Y().getValue(), IImShareServiceKt.LIZLLL(C1081400e8d.LIZLLL(abstractC1088120eJT4.Z())), z2);
                                    if (z2 && (abstractC1069140dorZ = abstractC1088120eJT4.Z()) != null && (extras = C1081400e8d.LIZLLL(abstractC1069140dorZ).getExtras()) != null) {
                                        extras.putStringArrayList(ExtraKey.visibleInFirstScreen.getValue(), new ArrayList<>(scrollPresenter.d));
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, AFLambdaS353S0000000_1.get$arr$(280));
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }
    }
}
