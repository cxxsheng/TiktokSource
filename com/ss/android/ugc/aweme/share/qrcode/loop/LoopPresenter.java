package com.ss.android.ugc.aweme.share.qrcode.loop;

import X.AbstractC1069060doj;
import X.C1065070diI;
import X.C1069070dok;
import X.C1088910eKk;
import X.C1089070eL0;
import X.C1089090eL2;
import X.C1089130eL6;
import X.C1090390eN8;
import X.C1214150hak;
import X.C511990Jvm;
import X.C689430QuI;
import X.C782320Ufj;
import X.C816830VuI;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.loop.land.CenterZoomLayoutManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class LoopPresenter extends QPresenter {
    public final int a;
    public List<QUIModule> b = new ArrayList();

    public LoopPresenter(int i) {
        this.a = i;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1090390eN8 c1090390eN8LIZJ;
        DialogFragment dialogFragment;
        C1089090eL2 c1089090eL2;
        MutableLiveData<Integer> mutableLiveData;
        DialogFragment dialogFragment2;
        C782320Ufj c782320Ufj;
        MutableLiveData<Boolean> mutableLiveData2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind list ");
        sb.append(this.b.size());
        sb.append(" model !is PanelModel ");
        boolean z = qModel instanceof C1069070dok;
        sb.append(!z);
        CrashlyticsWrapper.log("LoopPresenter", StringBuilderCache.release(sb));
        if (!z) {
            return;
        }
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rou);
        final DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lp_);
        Ref.IntRef intRef = new Ref.IntRef();
        final C1069070dok c1069070dok = (C1069070dok) qModel;
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        if (abstractC1069060doj != null && (dialogFragment2 = abstractC1069060doj.LIZLLL) != null && (c782320Ufj = (C782320Ufj) C1065070diI.LIZ(c1069070dok, C782320Ufj.class, null)) != null && (mutableLiveData2 = c782320Ufj.b) != null) {
            mutableLiveData2.observe(dialogFragment2, new C511990Jvm(new ALambdaS102S0400000_24(qModel, this, intRef, recyclerView, 14)));
        }
        AbstractC1069060doj abstractC1069060doj2 = c1069070dok.l;
        if (abstractC1069060doj2 != null && (dialogFragment = abstractC1069060doj2.LIZLLL) != null && (c1089090eL2 = (C1089090eL2) C1065070diI.LIZ(c1069070dok, C1089090eL2.class, null)) != null && (mutableLiveData = c1089090eL2.b) != null) {
            mutableLiveData.observe(dialogFragment, new C511990Jvm(new ALambdaS908S0100000_24(recyclerView, 632)));
        }
        if (this.a == 1) {
            if (C1089070eL0.LIZ(getQContext().context())) {
                ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = C689430QuI.LIZ(171);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
                C1214150hak.LJII(recyclerView, C689430QuI.LIZ(16));
            } else {
                C1214150hak.LJII(recyclerView, C689430QuI.LIZ(40));
            }
        }
        if (this.b.isEmpty()) {
            recyclerView.setVisibility(8);
            dmtTextView.setVisibility(8);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onBind list ");
        sb2.append(this.b.size());
        CrashlyticsWrapper.log("LoopPresenter", StringBuilderCache.release(sb2));
        Intrinsics.checkNotNull(recyclerView);
        Intrinsics.checkNotNull(dmtTextView);
        final List<QUIModule> list = this.b;
        final Context context = getQContext().context();
        RecyclerView.Adapter<C816830VuI> adapter = new RecyclerView.Adapter<C816830VuI>(list, context, c1069070dok) { // from class: X.0VuH
            public final List<QUIModule> a;
            public final Context b;
            public final C1069070dok c;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                return i;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                final QUIManager qUIManager = new QUIManager();
                qUIManager.init(this.a.get(i), this.b, true);
                qUIManager.bind(this.a.get(i).getClass(), this.c);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onCreateViewHolder viewType ");
                sb3.append(i);
                sb3.append(" listSize ");
                sb3.append(this.a.size());
                CrashlyticsWrapper.log("LoopAdapter", StringBuilderCache.release(sb3));
                return new RecyclerView.ViewHolder(qUIManager) { // from class: X.0VuI
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(qUIManager.rootView());
                        Intrinsics.checkNotNullParameter(qUIManager, "uiManager");
                    }
                };
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(c1069070dok, "model");
                this.a = list;
                this.b = context;
                this.c = c1069070dok;
            }
        };
        final CenterZoomLayoutManager centerZoomLayoutManager = new CenterZoomLayoutManager(recyclerView.getContext(), this.a);
        recyclerView.setLayoutManager(centerZoomLayoutManager);
        recyclerView.setAdapter(adapter);
        new PagerSnapHelper().attachToRecyclerView(recyclerView);
        final int i = this.a;
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(i) { // from class: X.0eL9
            public final int a;

            {
                this.a = i;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int height;
                int height2;
                int width;
                int width2;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int itemCount = state.getItemCount();
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getItemOffsets count ");
                sb3.append(itemCount);
                sb3.append(" pos ");
                sb3.append(childAdapterPosition);
                sb3.append(" orientation ");
                sb3.append(this.a);
                CrashlyticsWrapper.log("CenterItemDecoration", StringBuilderCache.release(sb3));
                if (childAdapterPosition == 0 || childAdapterPosition == itemCount - 1) {
                    if (this.a == 0) {
                        if (view.getWidth() == 0) {
                            Context context2 = view.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            if (C1089070eL0.LIZ(context2)) {
                                width = C689430QuI.LIZ(182);
                            } else {
                                width = C689430QuI.LIZ(238);
                            }
                        } else {
                            width = view.getWidth();
                        }
                        if (parent.getWidth() == 0) {
                            width2 = UIUtils.getScreenWidth(view.getContext());
                        } else {
                            width2 = parent.getWidth();
                        }
                        int i2 = (int) ((width2 - width) * 0.5f);
                        if (childAdapterPosition == 0) {
                            outRect.left = i2;
                        } else if (childAdapterPosition == itemCount - 1) {
                            outRect.right = i2;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("getItemOffsets offset ");
                        sb4.append(i2);
                        sb4.append(" pos ");
                        sb4.append(childAdapterPosition);
                        sb4.append(" parent width ");
                        sb4.append(width2);
                        sb4.append(" view width ");
                        sb4.append(width);
                        sb4.append(" offset ");
                        sb4.append(i2);
                        CrashlyticsWrapper.log("CenterItemDecoration", StringBuilderCache.release(sb4));
                        return;
                    }
                    if (view.getHeight() == 0) {
                        Context context3 = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        if (C1089070eL0.LIZ(context3)) {
                            height = C689430QuI.LIZ(218);
                        } else {
                            height = C689430QuI.LIZ(297);
                        }
                    } else {
                        height = view.getHeight();
                    }
                    if (parent.getHeight() == 0) {
                        height2 = UIUtils.getScreenHeight(view.getContext());
                    } else {
                        height2 = parent.getHeight();
                    }
                    int i3 = (int) ((height2 - height) * 0.5f);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("getItemOffsets offset ");
                    sb5.append(i3);
                    sb5.append(" pos ");
                    sb5.append(childAdapterPosition);
                    sb5.append(" parent height ");
                    sb5.append(parent.getHeight());
                    sb5.append(" view height ");
                    sb5.append(height);
                    CrashlyticsWrapper.log("CenterItemDecoration", StringBuilderCache.release(sb5));
                    if (childAdapterPosition == 0) {
                        outRect.top = i3;
                    } else {
                        if (childAdapterPosition != itemCount - 1) {
                            return;
                        }
                        outRect.bottom = i3;
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0eL5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), this);
                if (this.a == 0) {
                    centerZoomLayoutManager.LJIILLIIL();
                } else {
                    centerZoomLayoutManager.LJIIZILJ();
                }
            }
        });
        dmtTextView.setText(U(1, this.b.size()));
        final int size = this.b.size();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        dmtTextView.setText(U(1, size));
        T(intRef2.element, 0, c1069070dok, dmtTextView, size);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0eL8
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (i2 == 0) {
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                    int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("addOnScrollListener fist complete visible item pos ");
                    sb3.append(iFindFirstCompletelyVisibleItemPosition);
                    sb3.append(" last complete visible item pos ");
                    sb3.append(iFindLastCompletelyVisibleItemPosition);
                    sb3.append(" first pos ");
                    sb3.append(iFindFirstVisibleItemPosition);
                    sb3.append(" last pos ");
                    sb3.append(iFindLastVisibleItemPosition);
                    CrashlyticsWrapper.log("LoopPresenter", StringBuilderCache.release(sb3));
                    if (iFindFirstCompletelyVisibleItemPosition != iFindLastCompletelyVisibleItemPosition) {
                        if (this.a.a == 0) {
                            float width = linearLayoutManager.getWidth() / 2.0f;
                            float width2 = linearLayoutManager.getWidth();
                            int i3 = iFindLastVisibleItemPosition + 1;
                            while (iFindFirstVisibleItemPosition < i3) {
                                Intrinsics.checkNotNull(linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition));
                                float decoratedRight = (linearLayoutManager.getDecoratedRight(r0) + linearLayoutManager.getDecoratedLeft(r0)) / 2.0f;
                                float f = decoratedRight - width;
                                if (Math.abs(f) < width2) {
                                    width2 = Math.abs(f);
                                    iFindFirstCompletelyVisibleItemPosition = iFindFirstVisibleItemPosition;
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("orientation ");
                                sb4.append(this.a.a);
                                sb4.append(" childMidPoint ");
                                sb4.append(decoratedRight);
                                sb4.append(" midPoint ");
                                sb4.append(width);
                                sb4.append(" minGap ");
                                sb4.append(width2);
                                sb4.append(" i ");
                                sb4.append(iFindFirstVisibleItemPosition);
                                CrashlyticsWrapper.log("LoopPresenter", StringBuilderCache.release(sb4));
                                iFindFirstVisibleItemPosition++;
                            }
                        } else {
                            float height = linearLayoutManager.getHeight() / 2.0f;
                            float height2 = linearLayoutManager.getHeight();
                            int i4 = iFindLastVisibleItemPosition + 1;
                            while (iFindFirstVisibleItemPosition < i4) {
                                Intrinsics.checkNotNull(linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition));
                                float decoratedBottom = (linearLayoutManager.getDecoratedBottom(r0) + linearLayoutManager.getDecoratedTop(r0)) / 2.0f;
                                float f2 = decoratedBottom - height;
                                if (Math.abs(f2) < height2) {
                                    height2 = Math.abs(f2);
                                    iFindFirstCompletelyVisibleItemPosition = iFindFirstVisibleItemPosition;
                                }
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("orientation ");
                                sb5.append(this.a.a);
                                sb5.append(" childMidPoint ");
                                sb5.append(decoratedBottom);
                                sb5.append(" midPoint ");
                                sb5.append(height);
                                sb5.append(" minGap ");
                                sb5.append(height2);
                                sb5.append(" pos ");
                                sb5.append(iFindFirstCompletelyVisibleItemPosition);
                                CrashlyticsWrapper.log("LoopPresenter", StringBuilderCache.release(sb5));
                                iFindFirstVisibleItemPosition++;
                            }
                        }
                    }
                    this.a.T(intRef2.element, iFindFirstCompletelyVisibleItemPosition, c1069070dok, dmtTextView, size);
                    intRef2.element = iFindFirstCompletelyVisibleItemPosition;
                }
            }
        });
        AbstractC1069060doj abstractC1069060doj3 = c1069070dok.l;
        if (abstractC1069060doj3 != null && (c1090390eN8LIZJ = C1088910eKk.LIZJ(abstractC1069060doj3)) != null) {
            c1090390eN8LIZJ.LIZJ();
        }
    }

    public final String U(int i, int i2) {
        String string = getQContext().context().getString(R.string.__res_0x7f1172d5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void T(int i, int i2, C1069070dok c1069070dok, DmtTextView dmtTextView, int i3) {
        LiveSharePackage liveSharePackage;
        ShareParams shareParams;
        MutableLiveData<Integer> mutableLiveData;
        if (i2 == i) {
            return;
        }
        SharePackage sharePackageLIZIZ = null;
        C1089090eL2 c1089090eL2 = (C1089090eL2) C1065070diI.LIZ(c1069070dok, C1089090eL2.class, null);
        if (c1089090eL2 != null && (mutableLiveData = c1089090eL2.a) != null) {
            mutableLiveData.setValue(Integer.valueOf(i2));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeItemView pos ");
        sb.append(i2);
        CrashlyticsWrapper.log("LoopPresenter", StringBuilderCache.release(sb));
        dmtTextView.setText(U(i2 + 1, i3));
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        if (abstractC1069060doj != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        }
        if ((sharePackageLIZIZ instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackageLIZIZ) != null && (shareParams = liveSharePackage.a) != null) {
            HashMap<String, String> logExtraParams = shareParams.getLogExtraParams();
            Intrinsics.checkNotNullExpressionValue(logExtraParams, "getLogExtraParams(...)");
            logExtraParams.put("content_number", String.valueOf(i2));
            C1089130eL6 c1089130eL6 = new C1089130eL6();
            c1089130eL6.LIZ = shareParams.getLogExtraParams();
            EventBusWrapper.post(c1089130eL6);
        }
    }
}
