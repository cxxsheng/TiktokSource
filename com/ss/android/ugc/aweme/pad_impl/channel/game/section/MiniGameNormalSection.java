package com.ss.android.ugc.aweme.pad_impl.channel.game.section;

import X.C0XNL;
import X.C109X;
import X.C10AI;
import X.C10BO;
import X.C10BT;
import X.C1411705Xs;
import X.C19243410Ab;
import X.C19243510Ac;
import X.C19243710Ae;
import X.C19244510Am;
import X.C19244810Ap;
import X.C19244910Aq;
import X.C19245410Av;
import X.C19248510Ca;
import Y.ASListenerS26S0100000_38;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelSectionHeaderType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MiniGameNormalSection extends C10BO {
    public final ChannelDataViewModel f;
    public final Context g;
    public RecyclerView.ItemDecoration h;
    public final DmtTextView i;
    public final RecyclerView j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxImageView f11501m;
    public final Lazy n;
    public final ASListenerS26S0100000_38 o;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C10BO
    public final void k2() {
        C19244510Am c19244510AmLJIIIIZZ;
        C19244910Aq c19244910Aq = (C19244910Aq) this.a;
        int iIntValue = 0;
        if (c19244910Aq != null && !c19244910Aq.LJIIIZ) {
            c19244910Aq.LJIIIZ = true;
            RecyclerView.Adapter adapter = null;
            if (c19244910Aq != null) {
                c19244510AmLJIIIIZZ = c19244910Aq.LJIIIIZZ();
            } else {
                c19244510AmLJIIIIZZ = null;
            }
            String strLIZ = C19243510Ac.LIZ(c19244510AmLJIIIIZZ);
            Integer num = this.c;
            if (num != null) {
                iIntValue = num.intValue();
            }
            C19248510Ca.LIZIZ(strLIZ, iIntValue);
            RecyclerView recyclerView = this.j;
            if (recyclerView != null) {
                adapter = recyclerView.getAdapter();
            }
            C10BT c10bt = (C10BT) adapter;
            if (c10bt != null) {
                c10bt.LLLLJI();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameNormalSection(ChannelDataViewModel mainViewModel, Context context, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = mainViewModel;
        this.g = context;
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sut);
        this.j = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r_8_res_0x7f0a78f6);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.suq);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sug);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.suh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f11501m = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 603));
        this.o = new ASListenerS26S0100000_38(this, 10);
    }

    @Override // X.C10BO
    public final void h2(RecyclerView mRecyclerView, final C19244910Aq section, final int i) {
        Integer numLIZIZ;
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZLLL;
        int iLIZLLL2;
        Integer numValueOf;
        final int iIntValue;
        int iI2;
        Integer numValueOf2;
        C10AI c10aiLIZ;
        C19243710Ae c19243710AeLIZLLL;
        C10AI c10aiLIZ2;
        C19243710Ae c19243710AeLIZLLL2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(section, "section");
        super.h2(mRecyclerView, section, i);
        RecyclerView.ItemDecoration itemDecoration = this.h;
        if (itemDecoration != null && (recyclerView = this.j) != null) {
            recyclerView.removeItemDecoration(itemDecoration);
        }
        this.i.setText(C19243510Ac.LIZ(section.LJIIIIZZ()));
        C19244510Am c19244510AmLJIIIIZZ = section.LJIIIIZZ();
        if (c19244510AmLJIIIIZZ != null) {
            numLIZIZ = c19244510AmLJIIIIZZ.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        int value = PadChannelSectionHeaderType.NORMAL.getValue();
        final int iIntValue2 = 0;
        if (numLIZIZ != null && numLIZIZ.intValue() == value) {
            this.k.setVisibility(8);
            this.l.setVisibility(8);
        } else {
            int value2 = PadChannelSectionHeaderType.MIX.getValue();
            if (numLIZIZ != null && numLIZIZ.intValue() == value2) {
                this.l.setVisibility(8);
                View view = this.k;
                if (view != null) {
                    view.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04kQ
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1227504kQ.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1227504kQ viewOnClickListenerC1227504kQ, View view2) {
                            String simpleName;
                            viewOnClickListenerC1227504kQ.getClass();
                            NoDoubleClickUtils.isDoubleClick(view2);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1227504kQ.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.sec4.MiniGameNormalSection$bindView$2$1", "com_ss_android_ugc_aweme_pad_impl_channel_game_section_MiniGameNormalSection$bindView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            } else {
                int value3 = PadChannelSectionHeaderType.REFRESH.getValue();
                if (numLIZIZ != null && numLIZIZ.intValue() == value3) {
                    this.k.setVisibility(8);
                    View view2 = this.l;
                    if (view2 != null) {
                        view2.setVisibility(0);
                        ((DoubleColorBallAnimationView) this.n.getValue()).setVisibility(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.game.section.MiniGameNormalSection$bindView$3$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                ViewEventTracker.onViewClick(view3);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view3);
                                } else {
                                    OperateMonitor.onClick(view3, MiniGameNormalSection$bindView$3$1.class.getName());
                                    LIZ(this, view3);
                                }
                            }

                            public static void LIZ(MiniGameNormalSection$bindView$3$1 miniGameNormalSection$bindView$3$1, View view3) {
                                int size;
                                miniGameNormalSection$bindView$3$1.getClass();
                                String simpleName = null;
                                if (!NoDoubleClickUtils.isDoubleClick(view3)) {
                                    MiniGameNormalSection miniGameNormalSection = miniGameNormalSection$bindView$3$1.a;
                                    miniGameNormalSection.f11501m.setVisibility(8);
                                    DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) miniGameNormalSection.n.getValue();
                                    if (doubleColorBallAnimationView != null) {
                                        doubleColorBallAnimationView.setVisibility(0);
                                    }
                                    C19248510Ca.LIZ(i, C19243510Ac.LIZ(section.LJIIIIZZ()), "play_icon", null, null);
                                    String strLJIIIZ = section.LJIIIZ();
                                    if (strLJIIIZ != null) {
                                        MiniGameNormalSection miniGameNormalSection2 = miniGameNormalSection$bindView$3$1.a;
                                        int i2 = i;
                                        C19244910Aq c19244910Aq = section;
                                        ChannelDataViewModel channelDataViewModel = miniGameNormalSection2.f;
                                        ArrayList<C19244810Ap> arrayListLIZJ = c19244910Aq.LIZJ();
                                        if (arrayListLIZJ != null) {
                                            size = arrayListLIZJ.size();
                                        } else {
                                            size = 10;
                                        }
                                        channelDataViewModel.cl1(i2, strLJIIIZ, size, new ALambdaS922S0100000_38(miniGameNormalSection2, 621));
                                    }
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(miniGameNormalSection$bindView$3$1.toString());
                                        sb.append(',');
                                        if (view3 != null) {
                                            simpleName = view3.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.sec4.MiniGameNormalSection$bindView$3$1", "com_ss_android_ugc_aweme_pad_impl_channel_game_section_MiniGameNormalSection$bindView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindView ");
        sb.append((Object) this.i.getText());
        C109X.LIZLLL("MiniGameNormalSection", StringBuilderCache.release(sb));
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 != null) {
            recyclerView3.setNestedScrollingEnabled(false);
        }
        C19243410Ab c19243410AbLJI = section.LJI();
        if (c19243410AbLJI != null && (c19243710AeLIZLLL2 = c19243410AbLJI.LIZLLL()) != null) {
            iLIZIZ = c19243710AeLIZLLL2.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        C19243410Ab c19243410AbLJI2 = section.LJI();
        if (c19243410AbLJI2 != null && (c10aiLIZ2 = c19243410AbLJI2.LIZ()) != null) {
            iLIZIZ2 = c10aiLIZ2.LIZIZ();
        } else {
            iLIZIZ2 = 0;
        }
        final int iI22 = C10BO.i2(Integer.valueOf(iLIZIZ + iLIZIZ2));
        C19243410Ab c19243410AbLJI3 = section.LJI();
        if (c19243410AbLJI3 != null && (c19243710AeLIZLLL = c19243410AbLJI3.LIZLLL()) != null) {
            iLIZLLL = c19243710AeLIZLLL.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        C19243410Ab c19243410AbLJI4 = section.LJI();
        if (c19243410AbLJI4 != null && (c10aiLIZ = c19243410AbLJI4.LIZ()) != null) {
            iLIZLLL2 = c10aiLIZ.LIZLLL();
        } else {
            iLIZLLL2 = 0;
        }
        int iI23 = C10BO.i2(Integer.valueOf(iLIZLLL + iLIZLLL2));
        int i2 = iI22 * 2;
        Lazy lazy = PadUiUtil.LIZ;
        if (PadUiUtil.LIZJ(this.g)) {
            C19245410Av c19245410AvLIZLLL = section.LIZLLL();
            if (c19245410AvLIZLLL != null) {
                numValueOf = Integer.valueOf(c19245410AvLIZLLL.LIZIZ());
            } else {
                return;
            }
        } else {
            C19245410Av c19245410AvLIZLLL2 = section.LIZLLL();
            if (c19245410AvLIZLLL2 != null) {
                numValueOf = Integer.valueOf(c19245410AvLIZLLL2.LIZLLL());
            } else {
                return;
            }
        }
        if (numValueOf != null) {
            C19245410Av c19245410AvLIZLLL3 = section.LIZLLL();
            if (c19245410AvLIZLLL3 != null) {
                iI2 = C10BO.i2(Integer.valueOf(c19245410AvLIZLLL3.LJFF()));
                iIntValue = C10BO.i2(Integer.valueOf(c19245410AvLIZLLL3.LIZJ()));
            } else {
                iIntValue = 0;
                iI2 = 0;
            }
            if (numValueOf.intValue() >= 8) {
                int measuredWidth = mRecyclerView.getMeasuredWidth() - i2;
                int iI24 = C10BO.i2(82);
                while (numValueOf.intValue() * iI24 > measuredWidth) {
                    numValueOf = Integer.valueOf(numValueOf.intValue() - 1);
                }
                iIntValue = (measuredWidth - (numValueOf.intValue() * iI24)) / (numValueOf.intValue() - 1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rowCount=");
                sb2.append(numValueOf);
                sb2.append(", cardPadding=");
                sb2.append(iIntValue);
                C109X.LIZ("MiniGameNormalSection", StringBuilderCache.release(sb2));
            }
            this.j.removeOnScrollListener(this.o);
            if (section.LJIIJ() == SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL.getValue()) {
                ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, marginLayoutParams);
                final int measuredWidth2 = ((mRecyclerView.getMeasuredWidth() - i2) - ((numValueOf.intValue() - 1) * iIntValue)) / numValueOf.intValue();
                this.j.setLayoutManager(new LinearLayoutManager(this.g, 0, false));
                RecyclerView recyclerView4 = this.j;
                if (recyclerView4 != null) {
                    final Context context = this.g;
                    Integer num = this.c;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    }
                    recyclerView4.setAdapter(new C10BT(measuredWidth2, iIntValue2, context, section) { // from class: X.10BV
                        public final C19244910Aq d;
                        public final int e;
                        public final int f;

                        @Override // X.C10BT
                        public final int LLLLIL() {
                            return this.f;
                        }

                        @Override // X.C10BT, androidx.recyclerview.widget.RecyclerView.Adapter
                        public final int getItemCount() {
                            ArrayList<C19244810Ap> arrayListLIZJ = this.d.LIZJ();
                            if (arrayListLIZJ != null) {
                                return arrayListLIZJ.size();
                            }
                            return 0;
                        }

                        @Override // X.C10BT, androidx.recyclerview.widget.RecyclerView.Adapter
                        public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
                            onBindViewHolder((C10BY) viewHolder, i3);
                        }

                        @Override // X.C10BT
                        /* renamed from: LLLLL */
                        public final void onBindViewHolder(C10BY holder, int i3) {
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            super.onBindViewHolder(holder, i3);
                            C19245410Av c19245410AvLIZLLL4 = this.d.LIZLLL();
                            if (c19245410AvLIZLLL4 != null) {
                                float fFloatValue = Float.valueOf(c19245410AvLIZLLL4.LIZ()).floatValue();
                                int i4 = this.e;
                                holder.i2(i4, (int) (fFloatValue * i4));
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(section, 0, iIntValue2);
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(section, "section");
                            this.d = section;
                            this.e = measuredWidth2;
                            this.f = iIntValue2;
                        }
                    });
                }
                this.h = new RecyclerView.ItemDecoration(iI22, iIntValue) { // from class: X.05Xp
                    public final int a;
                    public final int b;

                    {
                        this.a = iI22;
                        this.b = iIntValue;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                        int i3;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view3, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view3, parent, state);
                        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        int viewLayoutPosition = ((RecyclerView.LayoutParams) layoutParams2).getViewLayoutPosition();
                        int i4 = 0;
                        if (viewLayoutPosition == 0) {
                            i3 = this.a;
                        } else if (viewLayoutPosition == state.getItemCount() - 1) {
                            i3 = this.b;
                            i4 = this.a;
                        } else {
                            i3 = this.b;
                        }
                        outRect.left = i3;
                        outRect.right = i4;
                    }
                };
                this.j.addOnScrollListener(this.o);
            } else {
                ViewGroup.LayoutParams layoutParams2 = this.j.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.leftMargin = iI22;
                marginLayoutParams2.rightMargin = iI23;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, marginLayoutParams2);
                this.j.setLayoutManager(new GridLayoutManager(this.g, numValueOf.intValue()));
                RecyclerView recyclerView5 = this.j;
                if (recyclerView5 != null) {
                    int iIntValue3 = numValueOf.intValue();
                    Integer num2 = this.c;
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    }
                    recyclerView5.setAdapter(new C10BT(section, iIntValue3, iIntValue2));
                }
                this.h = new C1411705Xs(iIntValue, iI2);
            }
            RecyclerView.ItemDecoration itemDecoration2 = this.h;
            if (itemDecoration2 != null) {
                this.j.addItemDecoration(itemDecoration2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("bindView ");
            sb3.append((Object) this.i.getText());
            sb3.append(", rowCount=");
            sb3.append(numValueOf);
            sb3.append("，section=");
            ArrayList<C19244810Ap> arrayListLIZJ = section.LIZJ();
            if (arrayListLIZJ != null) {
                numValueOf2 = Integer.valueOf(arrayListLIZJ.size());
            } else {
                numValueOf2 = null;
            }
            sb3.append(numValueOf2);
            C109X.LIZ("MiniGameNormalSection", StringBuilderCache.release(sb3));
        }
    }
}
