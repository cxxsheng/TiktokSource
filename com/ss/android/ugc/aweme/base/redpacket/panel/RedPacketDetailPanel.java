package com.ss.android.ugc.aweme.base.redpacket.panel;

import X.AbstractC21379418er;
import X.C1111090euW;
import X.C1118040f5j;
import X.C1146920fqJ;
import X.C1146930fqK;
import X.C1394705Re;
import X.C18RL;
import X.C21379518es;
import Y.ACListenerS1S0201000_2;
import Y.ACListenerS1S0301000_2;
import Y.ATListenerS251S0000000_17;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.redpacket.activity.RedPacketActivity;
import com.ss.android.ugc.aweme.base.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RedPacketDetailPanel extends AbstractC21379418er {
    public final C18RL LIZJ;
    public final Lazy LIZLLL;
    public ConstraintLayout LJ;
    public DuxImageView LJFF;
    public DuxImageView LJI;
    public LinearLayout LJII;
    public DuxAvatar LJIIIIZZ;
    public DuxTextView LJIIIZ;
    public DuxTextView LJIIJ;
    public DuxTextView LJIIJJI;
    public LinearLayout LJIIL;
    public DuxTextView LJIILIIL;
    public DuxTextView LJIILJJIL;
    public DuxTextView LJIILL;
    public DuxTextView LJIILLIIL;
    public DuxTextView LJIIZILJ;
    public RecyclerView LJIJ;
    public LinearLayout LJIJI;
    public ConstraintLayout LJIJJ;
    public DuxTextView LJIJJLI;
    public DuxTextView LJIL;
    public DuxTextView LJJ;
    public LinearLayout LJJI;
    public DuxTextView LJJIFFI;
    public C1146930fqK LJJII;
    public boolean LJJIII;

    @Override // X.AbstractC21379418er
    public final RedPacketActivity.PanelType LIZ() {
        return RedPacketActivity.PanelType.RED_PACKET_DETAIL;
    }

    public final RedPacketDetailViewModel LIZIZ() {
        return (RedPacketDetailViewModel) this.LIZLLL.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public final void LIZLLL() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d14c3, this.LIZIZ, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            this.LJ = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dr8);
            this.LJFF = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mu4);
            this.LJI = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mu5);
            this.LJII = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pgp);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pgn);
            this.LJIIIIZZ = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fx9);
            this.LJIIIZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._143_res_0x7f0ab6a2);
            this.LJIIJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2c__res_0x7f0ab88b);
            this.LJIIJJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1_m_res_0x7f0ab781);
            this.LJIIL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ko);
            this.LJIILJJIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x6z);
            this.LJIILIIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._26u_res_0x7f0abd37);
            this.LJIILL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._26v_res_0x7f0abd38);
            this.LJIILLIIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._207_res_0x7f0abc53);
            this.LJIJI = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pgq);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mvw);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mvx);
            this.LJIIZILJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._23p_res_0x7f0abcb9);
            this.LJIJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wpj);
            this.LJIJJ = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cj5);
            this.LJIJJLI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3e__res_0x7f0abf2a);
            this.LJIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3e__res_0x7f0abf2b);
            this.LJJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2_f_res_0x7f0abdcb);
            this.LJJI = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mft);
            this.LJJIFFI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x73);
        }
        DuxTextView duxTextView = this.LJJIFFI;
        if (duxTextView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(duxTextView, new ATListenerS251S0000000_17(1));
        }
    }

    public static void LJFF(C21379518es c21379518es, List list) {
        List<C1146920fqJ> listLIZ;
        List<C1146920fqJ> listLIZ2;
        if (c21379518es != null && (listLIZ = c21379518es.LIZ()) != null) {
            int size = listLIZ.size();
            for (int i = 0; i < size; i++) {
                if (c21379518es != null && (listLIZ2 = c21379518es.LIZ()) != null) {
                    ((ArrayList) list).add(listLIZ2.get(i));
                }
            }
        }
    }

    public final void LJI(C21379518es c21379518es, int i) {
        String strLIZIZ;
        Integer numLIZJ;
        String str;
        LinearLayout linearLayout;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateView is called, source = ");
        sb.append(i);
        ALog.i("RedPacketDetailPanel", StringBuilderCache.release(sb));
        if (c21379518es == null) {
            return;
        }
        LinearLayout linearLayout2 = this.LJJI;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setViewData is called, source = ");
        sb2.append(i);
        ALog.i("RedPacketDetailPanel", StringBuilderCache.release(sb2));
        C1111090euW.LIZ(c21379518es.LIZJ(), new ALambdaS981S0100000_44(this, 13));
        C1111090euW.LIZ(c21379518es.LJIIL(), new ALambdaS981S0100000_44(this, 14));
        DuxTextView duxTextView = this.LJIIIZ;
        String str2 = "";
        if (duxTextView != null) {
            String strLJIILIIL = c21379518es.LJIILIIL();
            if (strLJIILIIL == null) {
                strLJIILIIL = "";
            }
            duxTextView.setText(strLJIILIIL);
        }
        DuxTextView duxTextView2 = this.LJIIJ;
        if (duxTextView2 != null) {
            String strLJII = c21379518es.LJII();
            if (strLJII == null) {
                strLJII = "";
            }
            duxTextView2.setText(strLJII);
        }
        C1118040f5j c1118040f5jLJIIJJI = c21379518es.LJIIJJI();
        if (c1118040f5jLJIIJJI == null || (strLIZIZ = c1118040f5jLJIIJJI.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        if (strLIZIZ.length() == 0) {
            LinearLayout linearLayout3 = this.LJIIL;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            List<C1146920fqJ> listLIZ = c21379518es.LIZ();
            if (listLIZ != null && listLIZ.size() > 0) {
                DuxTextView duxTextView3 = this.LJIIZILJ;
                if (duxTextView3 != null) {
                    String strLIZIZ2 = c21379518es.LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "";
                    }
                    duxTextView3.setText(strLIZIZ2);
                }
            } else {
                DuxTextView duxTextView4 = this.LJIIJJI;
                if (duxTextView4 != null) {
                    String strLJI = c21379518es.LJI();
                    if (strLJI == null) {
                        strLJI = "";
                    }
                    duxTextView4.setText(strLJI);
                }
                DuxTextView duxTextView5 = this.LJIIJJI;
                if (duxTextView5 != null) {
                    duxTextView5.setVisibility(0);
                }
            }
        } else {
            C1118040f5j c1118040f5jLJIIJJI2 = c21379518es.LJIIJJI();
            if (c1118040f5jLJIIJJI2 != null && (numLIZJ = c1118040f5jLJIIJJI2.LIZJ()) != null && numLIZJ.intValue() == 1) {
                DuxTextView duxTextView6 = this.LJIILJJIL;
                if (duxTextView6 != null) {
                    duxTextView6.setText(strLIZIZ);
                }
                DuxTextView duxTextView7 = this.LJIILIIL;
                if (duxTextView7 != null) {
                    duxTextView7.setVisibility(0);
                }
            } else {
                DuxTextView duxTextView8 = this.LJIILJJIL;
                if (duxTextView8 != null) {
                    duxTextView8.setText(strLIZIZ);
                }
                DuxTextView duxTextView9 = this.LJIILL;
                if (duxTextView9 != null) {
                    duxTextView9.setVisibility(0);
                }
            }
            if (Intrinsics.areEqual(c21379518es.LJFF(), Boolean.TRUE)) {
                DuxTextView duxTextView10 = this.LJIILLIIL;
                if (duxTextView10 != null) {
                    String strLJIIJ = c21379518es.LJIIJ();
                    if (strLJIIJ == null) {
                        strLJIIJ = "";
                    }
                    duxTextView10.setText(strLJIIJ);
                }
                DuxTextView duxTextView11 = this.LJIILLIIL;
                if (duxTextView11 != null) {
                    duxTextView11.setVisibility(0);
                }
            }
            DuxTextView duxTextView12 = this.LJIIZILJ;
            if (duxTextView12 != null) {
                String strLIZIZ3 = c21379518es.LIZIZ();
                if (strLIZIZ3 == null) {
                    strLIZIZ3 = "";
                }
                duxTextView12.setText(strLIZIZ3);
            }
        }
        ArrayList arrayList = new ArrayList();
        LJFF(c21379518es, arrayList);
        RecyclerView recyclerView = this.LJIJ;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new C1394705Re(1, (int) UIUtils.dip2Px(this.LIZ, 20.0f)));
        }
        RecyclerView recyclerView2 = this.LJIJ;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(this.LIZ));
        }
        C1146930fqK c1146930fqK = new C1146930fqK(arrayList, i, c21379518es.LJIILJJIL(), new ALambdaS875S0100000_44(this, 152));
        this.LJJII = c1146930fqK;
        RecyclerView recyclerView3 = this.LJIJ;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(c1146930fqK);
        }
        if (LJ()) {
            DuxTextView duxTextView13 = this.LJIL;
            if (duxTextView13 != null) {
                String strLIZLLL = c21379518es.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                duxTextView13.setText(strLIZLLL);
            }
            DuxTextView duxTextView14 = this.LJJ;
            if (duxTextView14 != null) {
                String strLJ = c21379518es.LJ();
                if (strLJ == null) {
                    strLJ = "";
                }
                duxTextView14.setText(strLJ);
            }
        } else {
            DuxTextView duxTextView15 = this.LJIJJLI;
            if (duxTextView15 != null) {
                String strLIZLLL2 = c21379518es.LIZLLL();
                if (strLIZLLL2 == null) {
                    strLIZLLL2 = "";
                }
                duxTextView15.setText(strLIZLLL2);
            }
        }
        if (i != 1) {
            DuxImageView duxImageView = this.LJI;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            LinearLayout linearLayout4 = this.LJII;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(0);
            }
            List<C1146920fqJ> listLIZ2 = c21379518es.LIZ();
            if (listLIZ2 != null && listLIZ2.size() > 0 && (linearLayout = this.LJIJI) != null) {
                linearLayout.setVisibility(0);
            }
            ConstraintLayout constraintLayout = this.LJIJJ;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            if (LJ()) {
                DuxTextView duxTextView16 = this.LJIL;
                if (duxTextView16 != null) {
                    duxTextView16.setVisibility(0);
                }
                DuxTextView duxTextView17 = this.LJJ;
                if (duxTextView17 != null) {
                    duxTextView17.setVisibility(0);
                }
            } else {
                DuxTextView duxTextView18 = this.LJIJJLI;
                if (duxTextView18 != null) {
                    duxTextView18.setVisibility(0);
                }
            }
        }
        Boolean boolLJIILJJIL = c21379518es.LJIILJJIL();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_name", "incentive_redpacket");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        str2 = "click_system_msg";
                    }
                } else {
                    str2 = "check_red_packet_detail";
                }
            } else {
                str2 = "click_im_card";
            }
        } else {
            str2 = "open_red_packet";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (Intrinsics.areEqual(boolLJIILJJIL, Boolean.TRUE)) {
            str = "cold_free";
        } else {
            str = "go_on";
        }
        eventMapBuilderNewBuilder.appendParam("tag", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("red_inner_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.redpacket.utils.RedPacketEventHelper", "com.ss.android.ugc.aweme.base.redpacket.utils.RedPacketEventHelper", "reportRedInnerShowEvent", "(ILjava/lang/Boolean;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketDetailPanel(FragmentActivity ctx, ViewGroup container, C18RL redPacketInterface) {
        super(container, ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(redPacketInterface, "redPacketInterface");
        this.LIZJ = redPacketInterface;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        container.setVisibility(0);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(ctx, 153));
    }

    public final void LIZJ(C21379518es c21379518es, int i, Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initListener is called, source = ");
        sb.append(i);
        ALog.i("RedPacketDetailPanel", StringBuilderCache.release(sb));
        if (c21379518es == null) {
            return;
        }
        DuxImageView duxImageView = this.LJFF;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS1S0201000_2(i, c21379518es, this, 10));
        }
        DuxTextView duxTextView = this.LJIILLIIL;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS1S0201000_2(i, c21379518es, this, 11));
        }
        DuxTextView duxTextView2 = this.LJJ;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS1S0301000_2(i, num, c21379518es, this, 1));
        }
    }
}
