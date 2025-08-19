package com.ss.android.ugc.aweme.pad_impl.channel.cinema.section;

import O.O;
import X.AbstractC19245310Au;
import X.C0LSK;
import X.C0XNL;
import X.C109X;
import X.C10AE;
import X.C10AG;
import X.C10AH;
import X.C10AJ;
import X.C10AK;
import X.C10AW;
import X.C10CE;
import X.C10CJ;
import X.C10CQ;
import X.C1214150hak;
import X.C19243310Aa;
import X.C19243410Ab;
import X.C19244810Ap;
import X.C19244910Aq;
import X.C815570VsG;
import X.InterfaceC1700550uFG;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.ActionHandler;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.ActionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.OverScrollRecyclerView;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseLinearLayoutManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes33.dex */
public final class GridNormalSection extends BasePadChannelSection implements InterfaceC1700550uFG {
    public final PadChannelSectionType B;
    public int C;
    public volatile boolean C1;
    public boolean D;
    public boolean E;
    public ConstraintLayout F;
    public DuxTextView G;
    public SmartImageView H;
    public int H0;
    public OverScrollRecyclerView I;

    /* renamed from: J, reason: collision with root package name */
    public LinearLayout f11487J;
    public RecyclerView.ItemDecoration K;
    public C10CQ L;
    public int L0;
    public RecyclerView.ItemDecoration M;
    public final TransmitHandler N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11488O;
    public Map<ActionType, ActionHandler> P;
    public final C10AJ P0;
    public Integer Q;
    public Function1<? super BreakPointClass, Unit> R;
    public Function1<? super ViewGroup, ? extends AbstractC19245310Au> S;
    public Function1<? super Integer, ? extends RecyclerView.ItemDecoration> T;
    public C19244910Aq U;
    public ViewGroup.LayoutParams V;
    public final C10AK V0;
    public Map<Integer, Integer> W;
    public int b1;
    public int g1;
    public int p1;
    public Function1<? super RecyclerView, Unit> u1;
    public Function2<Object, ? super Integer, Unit> v1;
    public Function2<Object, ? super Integer, Unit> x1;
    public Function2<Object, ? super Integer, Unit> y1;

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final Object LIZLLL(Continuation<? super Unit> continuation) {
        return LJIILL(this, continuation);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public int getResId() {
        return R.layout.__res_0x7f0d2049;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public void setTopPadding(int i) {
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public PadChannelSectionType getSectionType() {
        return this.B;
    }

    @Override // X.InterfaceC1700550uFG
    public View getSectionView() {
        return getMContainerView();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final String LJ() {
        if (this.w) {
            return "天窗";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        QmiHandler.removeCallbacks2(this.N, this.V0);
        QmiHandler.removeCallbacks2(this.N, this.P0);
    }

    @Override // X.InterfaceC1700550uFG
    public final void LIZIZ() {
        ActionHandler actionHandler;
        Map<ActionType, ActionHandler> map = this.P;
        if (map != null && (actionHandler = map.get(ActionType.REFRESH)) != null) {
            ActionType actionType = ActionType.REFRESH_OVER;
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            if (C19243310Aa.LIZ[actionType.ordinal()] == 4) {
                TransmitHandler transmitHandler = actionHandler.LJIIIIZZ;
                QmiHandler.removeCallbacks2(transmitHandler, actionHandler.LJIIIZ);
                transmitHandler.post(actionHandler.LJIIIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIJJI() {
        String icon;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C10AW newHeaderInfo = getNewHeaderInfo();
        if (newHeaderInfo != null && (icon = newHeaderInfo.getIcon()) != null && icon.length() > 0) {
            SmartImageView smartImageView = this.H;
            if (smartImageView != null) {
                ViewExtensionsKt.LJIIIIZZ(smartImageView);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(icon);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
            DuxTextView duxTextView = this.G;
            if (duxTextView != null) {
                ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C1214150hak.LIZLLL(duxTextView), C1214150hak.LIZJ(duxTextView), C1214150hak.LIZ(duxTextView));
                }
            }
        }
    }

    public final void LJIILIIL() {
        OverScrollRecyclerView overScrollRecyclerView;
        try {
            OverScrollRecyclerView overScrollRecyclerView2 = this.I;
            if ((overScrollRecyclerView2 != null && overScrollRecyclerView2.isComputingLayout()) || (overScrollRecyclerView = this.I) == null || overScrollRecyclerView.getScrollState() != 0) {
                C109X.LJ("GridNormalSection", "recyclerView is computing layout or scrolling,post delay");
                this.N.postDelayed(this.P0, 50L);
                return;
            }
            RecyclerView.ItemDecoration itemDecoration = this.M;
            if (itemDecoration != null) {
                OverScrollRecyclerView overScrollRecyclerView3 = this.I;
                if (overScrollRecyclerView3 != null) {
                    overScrollRecyclerView3.addItemDecoration(itemDecoration);
                }
            } else {
                itemDecoration = null;
            }
            this.K = itemDecoration;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.sec4.gri1", "aitdec4saf1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("GridNormalSection", O.C("cannot notify dataset change:", e.getMessage()));
        }
    }

    public final void LJIILLIIL() {
        DuxTextView duxTextView;
        if (this.C1) {
            return;
        }
        View mContainerView = getMContainerView();
        if (mContainerView != null) {
            Integer num = this.Q;
            if (num != null) {
                mContainerView.setBackgroundColor(num.intValue());
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView, R.id.xlp);
            this.F = constraintLayout;
            SmartImageView smartImageView = null;
            if (constraintLayout != null) {
                duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.xls);
            } else {
                duxTextView = null;
            }
            this.G = duxTextView;
            ConstraintLayout constraintLayout2 = this.F;
            if (constraintLayout2 != null) {
                smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.xlq);
            }
            this.H = smartImageView;
            this.I = (OverScrollRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView, R.id.xlk);
            this.f11487J = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView, R.id.v_a_res_0x7f0a91da);
            ViewGroup.LayoutParams layoutParams = this.V;
            if (layoutParams != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mContainerView, layoutParams);
            }
        }
        this.C1 = true;
    }

    public final void LJIIZILJ() {
        OverScrollRecyclerView overScrollRecyclerView;
        OverScrollRecyclerView overScrollRecyclerView2;
        try {
            OverScrollRecyclerView overScrollRecyclerView3 = this.I;
            if ((overScrollRecyclerView3 != null && overScrollRecyclerView3.isComputingLayout()) || (overScrollRecyclerView = this.I) == null || overScrollRecyclerView.getScrollState() != 0) {
                C109X.LJ("GridNormalSection", "recyclerView is computing layout or scrolling,post delay");
                this.N.postDelayed(this.V0, 50L);
                return;
            }
            RecyclerView.ItemDecoration itemDecoration = this.K;
            if (itemDecoration != null && (overScrollRecyclerView2 = this.I) != null) {
                overScrollRecyclerView2.removeItemDecoration(itemDecoration);
            }
            this.K = null;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.sec4.gri1", "remitdec4saf1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("GridNormalSection", O.C("cannot notify dataset change:", e.getMessage()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LIZJ() {
        Integer numLIZJ;
        OverScrollRecyclerView overScrollRecyclerView;
        RecyclerView.ItemDecoration itemDecorationInvoke;
        OverScrollRecyclerView overScrollRecyclerView2;
        RecyclerView.ItemDecoration itemDecorationInvoke2;
        C19243410Ab c19243410AbLJI;
        Float fLJI;
        OverScrollRecyclerView overScrollRecyclerView3;
        int size;
        int size2 = 0;
        Object[] objArr = 0;
        final boolean z = true;
        if (!this.D) {
            if (getMInteractType() == SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL) {
                OverScrollRecyclerView overScrollRecyclerView4 = this.I;
                if (overScrollRecyclerView4 != null) {
                    overScrollRecyclerView4.g = true;
                    String str = getMPageKey().LIZ;
                    Context context = overScrollRecyclerView4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    overScrollRecyclerView4.setLayoutManager(new PadBaseLinearLayoutManager(context, true, str));
                }
            } else if (getMInteractType() == SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM && (overScrollRecyclerView3 = this.I) != null) {
                String str2 = getMPageKey().LIZ;
                Context context2 = overScrollRecyclerView3.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                overScrollRecyclerView3.setLayoutManager(new PadBaseGridLayoutManager(context2, this.H0, false, str2));
            }
            LJIIZILJ();
            if (this.K == null && this.f11488O) {
                ArrayList<C19244810Ap> mCardList = getMCardList();
                if (mCardList != null) {
                    size = mCardList.size();
                } else {
                    size = 0;
                }
                final int iMin = Math.min(size, this.C);
                final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.b1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                final int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.g1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                final Integer numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.p1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                final int i = 8;
                final Object[] objArr2 = objArr == true ? 1 : 0;
                this.M = new RecyclerView.ItemDecoration(iMin, iRoundToInt, iRoundToInt2, objArr2, numValueOf, i) { // from class: X.10A2
                    public final int a;
                    public final int b;
                    public final int c;
                    public final boolean d;
                    public final Integer e;
                    public int f;
                    public final SparseArray<Integer> g;

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        boolean z2;
                        int iIntValue;
                        int itemCount;
                        int i2;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        boolean z3 = false;
                        if (this.d) {
                            int childAdapterPosition = parent.getChildAdapterPosition(view);
                            DuxWindowAdaptManager.INSTANCE.getClass();
                            BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                            float fLJFF = DuxWindowAdaptManager.LJFF(null);
                            int i3 = (int) (((breakPointClassLJIIIZ.LIZIZ.LIZ / this.a) * fLJFF) + ((r2 - 1) * r3.LIZIZ));
                            int i4 = DuxWindowAdaptManager.LJI(null).LIZJ / this.a;
                            if (childAdapterPosition >= 0) {
                                RecyclerView.Adapter adapter = parent.getAdapter();
                                if (adapter != null) {
                                    itemCount = adapter.getItemCount();
                                } else {
                                    itemCount = this.a;
                                }
                                int i5 = childAdapterPosition % this.a;
                                if (i5 == 0) {
                                    z3 = true;
                                }
                                if (this.g.get(i5) == null) {
                                    SparseArray<Integer> sparseArray = this.g;
                                    if (z3) {
                                        i2 = this.b;
                                        this.f = i4 - (i3 + i2);
                                    } else {
                                        i2 = this.c - this.f;
                                        this.f = i4 - (i3 + i2);
                                    }
                                    sparseArray.put(i5, Integer.valueOf(i2));
                                }
                                Integer num = this.g.get(i5);
                                if (num != null) {
                                    outRect.left = num.intValue();
                                }
                                if (itemCount - childAdapterPosition > this.a) {
                                    outRect.bottom = this.c;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        int childAdapterPosition2 = parent.getChildAdapterPosition(view);
                        if (childAdapterPosition2 < 0) {
                            return;
                        }
                        int i6 = this.a;
                        if (i6 != 1 && (childAdapterPosition2 + 1) % i6 != 1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if ((childAdapterPosition2 + 1) % i6 == 0) {
                            z3 = true;
                        }
                        if (z2) {
                            outRect.left = this.b;
                        }
                        if (z3) {
                            Integer num2 = this.e;
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else {
                                iIntValue = this.b;
                            }
                            outRect.right = iIntValue;
                            return;
                        }
                        outRect.right = this.c;
                    }

                    {
                        z = (i & 8) != 0 ? false : objArr2;
                        num = (i & 16) != 0 ? null : numValueOf;
                        this.a = iMin;
                        this.b = iRoundToInt;
                        this.c = iRoundToInt2;
                        this.d = z;
                        this.e = num;
                        this.g = new SparseArray<>();
                    }
                };
                LJIILIIL();
            }
        }
        if (!this.D) {
            return;
        }
        C10AH mSectionGridConfig = getMSectionGridConfig();
        if (mSectionGridConfig != null && (fLJI = mSectionGridConfig.LJI()) != null) {
            float fFloatValue = fLJI.floatValue();
            DuxTextView duxTextView = this.G;
            if (duxTextView != null) {
                duxTextView.setTextSize(fFloatValue);
            }
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        C815570VsG c815570VsG = DuxWindowAdaptManager.LJIIIZ().LIZIZ;
        C19244910Aq c19244910Aq = this.U;
        if (c19244910Aq == null || (c19243410AbLJI = c19244910Aq.LJI()) == null || c19243410AbLJI.LIZIZ() == null) {
            int i2 = c815570VsG.LIZJ;
            ConstraintLayout constraintLayout = this.F;
            if (constraintLayout != null) {
                constraintLayout.setPadding(i2, constraintLayout.getPaddingTop(), i2, constraintLayout.getPaddingBottom());
            }
        }
        C10AH mSectionGridConfig2 = getMSectionGridConfig();
        if (mSectionGridConfig2 != null && (numLIZJ = mSectionGridConfig2.LIZJ()) != null) {
            final int iIntValue = numLIZJ.intValue();
            if ((getMInteractType() == SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM || getMInteractType() == SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM_TWO_ROW) && (overScrollRecyclerView = this.I) != null) {
                String str3 = getMPageKey().LIZ;
                Context context3 = overScrollRecyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                overScrollRecyclerView.setLayoutManager(new PadBaseGridLayoutManager(context3, iIntValue, true, str3));
                LJIIZILJ();
                if (this.K == null && this.f11488O) {
                    Function1<? super Integer, ? extends RecyclerView.ItemDecoration> function1 = this.T;
                    if (function1 == null || (itemDecorationInvoke = function1.invoke(Integer.valueOf(iIntValue))) == null) {
                        final int i3 = c815570VsG.LIZJ;
                        final int i4 = c815570VsG.LIZIZ;
                        final Integer num = null;
                        final int i5 = 16;
                        itemDecorationInvoke = new RecyclerView.ItemDecoration(iIntValue, i3, i4, z, num, i5) { // from class: X.10A2
                            public final int a;
                            public final int b;
                            public final int c;
                            public final boolean d;
                            public final Integer e;
                            public int f;
                            public final SparseArray<Integer> g;

                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                                boolean z2;
                                int iIntValue2;
                                int itemCount;
                                int i22;
                                Intrinsics.checkNotNullParameter(outRect, "outRect");
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                Intrinsics.checkNotNullParameter(state, "state");
                                boolean z3 = false;
                                if (this.d) {
                                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                                    DuxWindowAdaptManager.INSTANCE.getClass();
                                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                                    float fLJFF = DuxWindowAdaptManager.LJFF(null);
                                    int i32 = (int) (((breakPointClassLJIIIZ.LIZIZ.LIZ / this.a) * fLJFF) + ((r2 - 1) * r3.LIZIZ));
                                    int i42 = DuxWindowAdaptManager.LJI(null).LIZJ / this.a;
                                    if (childAdapterPosition >= 0) {
                                        RecyclerView.Adapter adapter = parent.getAdapter();
                                        if (adapter != null) {
                                            itemCount = adapter.getItemCount();
                                        } else {
                                            itemCount = this.a;
                                        }
                                        int i52 = childAdapterPosition % this.a;
                                        if (i52 == 0) {
                                            z3 = true;
                                        }
                                        if (this.g.get(i52) == null) {
                                            SparseArray<Integer> sparseArray = this.g;
                                            if (z3) {
                                                i22 = this.b;
                                                this.f = i42 - (i32 + i22);
                                            } else {
                                                i22 = this.c - this.f;
                                                this.f = i42 - (i32 + i22);
                                            }
                                            sparseArray.put(i52, Integer.valueOf(i22));
                                        }
                                        Integer num2 = this.g.get(i52);
                                        if (num2 != null) {
                                            outRect.left = num2.intValue();
                                        }
                                        if (itemCount - childAdapterPosition > this.a) {
                                            outRect.bottom = this.c;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                int childAdapterPosition2 = parent.getChildAdapterPosition(view);
                                if (childAdapterPosition2 < 0) {
                                    return;
                                }
                                int i6 = this.a;
                                if (i6 != 1 && (childAdapterPosition2 + 1) % i6 != 1) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if ((childAdapterPosition2 + 1) % i6 == 0) {
                                    z3 = true;
                                }
                                if (z2) {
                                    outRect.left = this.b;
                                }
                                if (z3) {
                                    Integer num22 = this.e;
                                    if (num22 != null) {
                                        iIntValue2 = num22.intValue();
                                    } else {
                                        iIntValue2 = this.b;
                                    }
                                    outRect.right = iIntValue2;
                                    return;
                                }
                                outRect.right = this.c;
                            }

                            {
                                z = (i5 & 8) != 0 ? false : z;
                                num = (i5 & 16) != 0 ? null : num;
                                this.a = iIntValue;
                                this.b = i3;
                                this.c = i4;
                                this.d = z;
                                this.e = num;
                                this.g = new SparseArray<>();
                            }
                        };
                    }
                    this.M = itemDecorationInvoke;
                    LJIILIIL();
                }
            }
            if (getMInteractType() == SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL && (overScrollRecyclerView2 = this.I) != null) {
                overScrollRecyclerView2.g = true;
                String str4 = getMPageKey().LIZ;
                Context context4 = overScrollRecyclerView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                overScrollRecyclerView2.setLayoutManager(new PadBaseLinearLayoutManager(context4, true, str4));
                LJIIZILJ();
                if (this.K == null && this.f11488O) {
                    Function1<? super Integer, ? extends RecyclerView.ItemDecoration> function12 = this.T;
                    if (function12 == null || (itemDecorationInvoke2 = function12.invoke(Integer.valueOf(iIntValue))) == null) {
                        ArrayList<C19244810Ap> mCardList2 = getMCardList();
                        if (mCardList2 != null) {
                            size2 = mCardList2.size();
                        }
                        final int iMin2 = Math.min(size2, this.C);
                        final int i6 = c815570VsG.LIZJ;
                        final int i7 = c815570VsG.LIZIZ;
                        final boolean z2 = false;
                        final Integer num2 = null;
                        final int i8 = 24;
                        itemDecorationInvoke2 = new RecyclerView.ItemDecoration(iMin2, i6, i7, z2, num2, i8) { // from class: X.10A2
                            public final int a;
                            public final int b;
                            public final int c;
                            public final boolean d;
                            public final Integer e;
                            public int f;
                            public final SparseArray<Integer> g;

                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                                boolean z22;
                                int iIntValue2;
                                int itemCount;
                                int i22;
                                Intrinsics.checkNotNullParameter(outRect, "outRect");
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                Intrinsics.checkNotNullParameter(state, "state");
                                boolean z3 = false;
                                if (this.d) {
                                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                                    DuxWindowAdaptManager.INSTANCE.getClass();
                                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                                    float fLJFF = DuxWindowAdaptManager.LJFF(null);
                                    int i32 = (int) (((breakPointClassLJIIIZ.LIZIZ.LIZ / this.a) * fLJFF) + ((r2 - 1) * r3.LIZIZ));
                                    int i42 = DuxWindowAdaptManager.LJI(null).LIZJ / this.a;
                                    if (childAdapterPosition >= 0) {
                                        RecyclerView.Adapter adapter = parent.getAdapter();
                                        if (adapter != null) {
                                            itemCount = adapter.getItemCount();
                                        } else {
                                            itemCount = this.a;
                                        }
                                        int i52 = childAdapterPosition % this.a;
                                        if (i52 == 0) {
                                            z3 = true;
                                        }
                                        if (this.g.get(i52) == null) {
                                            SparseArray<Integer> sparseArray = this.g;
                                            if (z3) {
                                                i22 = this.b;
                                                this.f = i42 - (i32 + i22);
                                            } else {
                                                i22 = this.c - this.f;
                                                this.f = i42 - (i32 + i22);
                                            }
                                            sparseArray.put(i52, Integer.valueOf(i22));
                                        }
                                        Integer num22 = this.g.get(i52);
                                        if (num22 != null) {
                                            outRect.left = num22.intValue();
                                        }
                                        if (itemCount - childAdapterPosition > this.a) {
                                            outRect.bottom = this.c;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                int childAdapterPosition2 = parent.getChildAdapterPosition(view);
                                if (childAdapterPosition2 < 0) {
                                    return;
                                }
                                int i62 = this.a;
                                if (i62 != 1 && (childAdapterPosition2 + 1) % i62 != 1) {
                                    z22 = false;
                                } else {
                                    z22 = true;
                                }
                                if ((childAdapterPosition2 + 1) % i62 == 0) {
                                    z3 = true;
                                }
                                if (z22) {
                                    outRect.left = this.b;
                                }
                                if (z3) {
                                    Integer num222 = this.e;
                                    if (num222 != null) {
                                        iIntValue2 = num222.intValue();
                                    } else {
                                        iIntValue2 = this.b;
                                    }
                                    outRect.right = iIntValue2;
                                    return;
                                }
                                outRect.right = this.c;
                            }

                            {
                                z = (i8 & 8) != 0 ? false : z2;
                                num = (i8 & 16) != 0 ? null : num2;
                                this.a = iMin2;
                                this.b = i6;
                                this.c = i7;
                                this.d = z;
                                this.e = num;
                                this.g = new SparseArray<>();
                            }
                        };
                    }
                    this.M = itemDecorationInvoke2;
                    LJIILIIL();
                }
            }
        }
    }

    public final void setInitialized(boolean z) {
        this.C1 = z;
    }

    @Override // X.InterfaceC1700550uFG
    public void setWindowConfigChangeListener(Function1<? super BreakPointClass, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.R = listener;
    }

    @Override // X.InterfaceC1700550uFG
    public void setRefreshAction(Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        setRefreshSectionListener(action);
    }

    private final void setUpNewHeader(C19244910Aq c19244910Aq) {
        CoroutineScope mCoroutineScope = getMCoroutineScope();
        if (mCoroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(mCoroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(c19244910Aq, this, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIIIZZ(BreakPointClass windowSizeClass) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        LIZJ();
        BasePadChannelSection.LJIIJ(this.I);
        Function1<? super BreakPointClass, Unit> function1 = this.R;
        if (function1 != null) {
            function1.invoke(windowSizeClass);
        }
    }

    private final void setMaxItems(C19244910Aq c19244910Aq) throws NumberFormatException {
        int i;
        String str;
        try {
            str = (String) ((HashMap) GsonUtil.fromJson(c19244910Aq.LJ(), (Class) new HashMap().getClass())).get("max_items");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.sec4.gri1", "semaxite", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZIZ("GridNormalSection", "get maxItems fail");
        }
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = UserPublishActiveness.INVALID_VALUE;
        }
        this.C = i;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.sec4.gri1", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_section_GridNormalSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    @Override // X.InterfaceC1700550uFG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List r21) {
        /*
            r20 = this;
            java.lang.String r0 = "dataList"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r2 = "pad_long_video_tab"
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r3 = r1.iterator()
        L12:
            boolean r0 = r3.hasNext()
            r4 = r20
            if (r0 == 0) goto L5a
            java.lang.Object r15 = r3.next()
            X.10Ap r11 = new X.10Ap
            r12 = 0
            r13 = 0
            java.util.Map<java.lang.Integer, java.lang.Integer> r1 = r4.W
            if (r1 == 0) goto L53
            if (r15 == 0) goto L51
            java.lang.Class r0 = r15.getClass()
            int r0 = r0.hashCode()
        L30:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L53
            int r14 = r0.intValue()
        L40:
            java.lang.Integer r18 = java.lang.Integer.valueOf(r13)
            r16 = r12
            r17 = r12
            r19 = r12
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            r10.add(r11)
            goto L12
        L51:
            r0 = 0
            goto L30
        L53:
            com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType r0 = com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType.AWEME
            int r14 = r0.getValue()
            goto L40
        L5a:
            X.10Aq r5 = r4.U
            if (r5 == 0) goto L6b
            r5.LJIIL(r10)
        L61:
            X.10CJ r1 = new X.10CJ
            r1.<init>(r2)
            r0 = 0
            r4.LJIIL(r5, r1, r0)
            return
        L6b:
            X.10Aq r5 = new X.10Aq
            r6 = 0
            r8 = 0
            r7 = r6
            r9 = r8
            r11 = r8
            r12 = r8
            r13 = r8
            r14 = r6
            r15 = r6
            r16 = r8
            r17 = r6
            r18 = r8
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection.LIZ(java.util.List):void");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection$setUpNewHeader$1", f = "GirdNormalSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection$setUpNewHeader$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C19244910Aq $section;
        public int label;
        public final /* synthetic */ GridNormalSection this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C19244910Aq c19244910Aq, GridNormalSection gridNormalSection, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$section = c19244910Aq;
            this.this$0 = gridNormalSection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$section, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:130:0x036f  */
        /* JADX WARN: Removed duplicated region for block: B:141:0x0416  */
        /* JADX WARN: Removed duplicated region for block: B:144:0x0420  */
        /* JADX WARN: Removed duplicated region for block: B:147:0x0425  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x042e  */
        /* JADX WARN: Removed duplicated region for block: B:172:0x04c2  */
        /* JADX WARN: Removed duplicated region for block: B:173:0x04c4  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0295  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r31) throws java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 1231
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIIZ(int i, ArrayList arrayList) {
        this.f11497t = i;
        setMCardList(arrayList);
        EventBus.getDefault().post(new C0LSK(0));
        LIZIZ();
        OverScrollRecyclerView overScrollRecyclerView = this.I;
        if (overScrollRecyclerView != null) {
            RecyclerView.ItemAnimator itemAnimator = overScrollRecyclerView.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.setChangeDuration(0L);
            }
            RecyclerView.Adapter adapter = overScrollRecyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.channel.common.card.adapter.PadChannelCardItemAdapter");
            ((C10AE) adapter).LLLLJI(arrayList);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.10AJ] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.10AK] */
    public GridNormalSection(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        PadChannelSectionType sectionType = PadChannelSectionType.GRID_NORMAL_SECTION;
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        super(context, attributeSet, sectionType);
        this.B = sectionType;
        this.C = UserPublishActiveness.INVALID_VALUE;
        this.D = true;
        this.E = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GridNormalSection_<init>_mHandler");
        this.N = transmitHandler;
        this.f11488O = true;
        this.H0 = 1;
        this.L0 = -1;
        this.P0 = new Runnable() { // from class: X.10AJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIILIIL();
            }
        };
        this.V0 = new Runnable() { // from class: X.10AK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ();
            }
        };
        this.b1 = 16;
        this.g1 = 12;
        this.p1 = 16;
    }

    public final void LJIILJJIL(List<C19244810Ap> list, C10AG c10ag) {
        Room room;
        C10CE.LIZ.getClass();
        C10CE.LIZIZ.clear();
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list != null) {
                    C19244810Ap c19244810Ap = list.get(i);
                    if (c19244810Ap != null && c19244810Ap.LJII() == PadChannelCardDataType.AWEME.getValue()) {
                        c10ag.LLJZIJLIL(new ALambdaS563S0200000_38(c10ag, this, 65));
                        C109X.LIZLLL("GridNormalSection", "add enterDetailPageCallback success!");
                        return;
                    }
                    C19244810Ap c19244810Ap2 = list.get(i);
                    if (c19244810Ap2 != null && c19244810Ap2.LJII() == PadChannelCardDataType.LIVE_ROOM.getValue()) {
                        Object objLIZJ = list.get(i).LIZJ();
                        if ((objLIZJ instanceof Room) && (room = (Room) objLIZJ) != null) {
                            C10CE.LIZ.getClass();
                            C10CE.LIZIZ.add(Long.valueOf(room.getId()));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJIILL(com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection.LJIILL(com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIL(C19244910Aq section, C10CJ pageKey, String str) throws NumberFormatException {
        C10AE c10ae;
        int i;
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        ArrayList<C19244810Ap> arrayListLIZJ = section.LIZJ();
        int i2 = 0;
        if (arrayListLIZJ == null || arrayListLIZJ.isEmpty()) {
            i2 = 8;
        }
        setVisibility(i2);
        OverScrollRecyclerView overScrollRecyclerView = this.I;
        if (overScrollRecyclerView != null && overScrollRecyclerView.getAdapter() != null) {
            OverScrollRecyclerView overScrollRecyclerView2 = this.I;
            if (overScrollRecyclerView2 != null) {
                RecyclerView.ItemAnimator itemAnimator = overScrollRecyclerView2.getItemAnimator();
                if (itemAnimator != null) {
                    itemAnimator.setChangeDuration(0L);
                }
                setUpCardGridInfo(section);
                RecyclerView.Adapter adapter = overScrollRecyclerView2.getAdapter();
                if ((adapter instanceof C10AE) && (c10ae = (C10AE) adapter) != null) {
                    LJIILJJIL(section.LIZJ(), c10ae);
                    c10ae.clearData();
                    c10ae.LLLJ(-1, section.LIZJ());
                    if (!this.D && (i = this.L0) > 0) {
                        int i3 = this.H0;
                        c10ae.q = i;
                        c10ae.r = i3;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        setMaxItems(section);
        super.LJIIL(section, pageKey, str);
        LJIILLIIL();
        setUpNewHeader(section);
    }

    public final void LJIJ(int i, int i2, int i3, int i4) {
        ConstraintLayout constraintLayout = this.F;
        if (constraintLayout != null) {
            constraintLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }
}
