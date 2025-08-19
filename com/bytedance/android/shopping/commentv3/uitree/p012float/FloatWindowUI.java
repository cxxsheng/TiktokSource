package com.bytedance.android.shopping.commentv3.uitree.p012float;

import X.C15QP;
import X.C15RB;
import X.C20559215Qd;
import X.C20559515Qg;
import X.C20559715Qi;
import X.C506110JmI;
import X.InterfaceC20556715Pe;
import X.InterfaceC20559415Qf;
import Y.ACListenerS79S0100000_42;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.CommentBtmId;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EntranceType;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.android.shopping.commentv3.base.BaseCommentUI;
import com.bytedance.android.shopping.commentv3.uitree.p012float.FloatWindowUI;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class FloatWindowUI extends BaseCommentUI<C20559215Qd, C20559715Qi> implements C15QP {
    public ImageView i;
    public ImageView j;

    /* renamed from: m, reason: collision with root package name */
    public int f7097m;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 55));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 54));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 56));

    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C15QT, X.C15QV, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QT
    public final InterfaceC20556715Pe LJI() {
        return new C20559215Qd(false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.15Qc] */
    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C15QT, X.C15QV
    public final void onCreate() {
        ImageView imageView;
        ImageView imageView2;
        int dp;
        int dp2;
        int dp3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        super.onCreate();
        View view = this.c;
        ViewGroup.LayoutParams layoutParams3 = null;
        if ((view instanceof ViewGroup) && view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0r0_res_0x7f0aae39);
        } else {
            imageView = null;
        }
        this.i = imageView;
        View view2 = this.c;
        if ((view2 instanceof ViewGroup) && view2 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rhf);
        } else {
            imageView2 = null;
        }
        this.j = imageView2;
        C20559515Qg c20559515Qg = this.g;
        if (c20559515Qg != null) {
            dp = c20559515Qg.LIZ(64);
        } else {
            dp = ECDensityUtil.INSTANCE.getDp(64);
        }
        C20559515Qg c20559515Qg2 = this.g;
        if (c20559515Qg2 != null) {
            dp2 = c20559515Qg2.LIZ(60);
        } else {
            dp2 = ECDensityUtil.INSTANCE.getDp(60);
        }
        C20559515Qg c20559515Qg3 = this.g;
        if (c20559515Qg3 != null) {
            dp3 = c20559515Qg3.LIZ(10);
        } else {
            dp3 = ECDensityUtil.INSTANCE.getDp(10);
        }
        View view3 = this.c;
        if (view3 != null) {
            layoutParams = view3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams3.width = dp;
            marginLayoutParams3.bottomMargin = dp2;
            View view4 = this.c;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams3);
            }
        }
        ImageView imageView3 = this.i;
        if (imageView3 != null) {
            layoutParams2 = imageView3.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams2.width = dp;
            marginLayoutParams2.height = dp;
            ImageView imageView4 = this.i;
            if (imageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView4, marginLayoutParams2);
            }
        }
        ImageView imageView5 = this.j;
        if (imageView5 != null) {
            layoutParams3 = imageView5.getLayoutParams();
        }
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams.width = dp;
            marginLayoutParams.height = dp;
            marginLayoutParams.topMargin = dp3;
            ImageView imageView6 = this.j;
            if (imageView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView6, marginLayoutParams);
            }
        }
        ImageView imageView7 = this.j;
        if (imageView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView7, new ACListenerS79S0100000_42(this, 13));
        }
        ImageView imageView8 = this.i;
        if (imageView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView8, new ACListenerS79S0100000_42(this, 14));
        }
        InterfaceC20559415Qf interfaceC20559415Qf = (InterfaceC20559415Qf) this.l.getValue();
        if (interfaceC20559415Qf != 0) {
            interfaceC20559415Qf.LIZ(new C15RB() { // from class: X.15Qc
                @Override // X.C15RB
                public final void LIZJ() {
                }

                @Override // X.C15RB
                public final void LIZIZ(int i) {
                    boolean z;
                    ImageView imageView9;
                    ImageView imageView10;
                    ImageView imageView11 = this.LIZ.i;
                    if (imageView11 != null && imageView11.getVisibility() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (i != 0) {
                            if (i == 1 && (imageView10 = this.LIZ.i) != null) {
                                imageView10.setAlpha(0.5f);
                            }
                        } else {
                            ImageView imageView12 = this.LIZ.i;
                            if (imageView12 != null) {
                                imageView12.setAlpha(1.0f);
                            }
                        }
                    }
                    ImageView imageView13 = this.LIZ.j;
                    if (imageView13 != null && imageView13.getVisibility() == 0) {
                        if (i != 0) {
                            if (i == 1 && (imageView9 = this.LIZ.j) != null) {
                                imageView9.setAlpha(0.5f);
                                return;
                            }
                            return;
                        }
                        ImageView imageView14 = this.LIZ.j;
                        if (imageView14 == null) {
                            return;
                        }
                        imageView14.setAlpha(1.0f);
                    }
                }

                @Override // X.C15RB
                public final void LIZ(int i) {
                    ImageView imageView9;
                    ImageView imageView10;
                    boolean z;
                    C20559215Qd c20559215Qd;
                    boolean z2;
                    String str;
                    String productId;
                    C20562315Ri c20562315Ri;
                    CommentParams commentParams;
                    FloatWindowUI floatWindowUI = this.LIZ;
                    floatWindowUI.f7097m = i;
                    if (i > ((Number) floatWindowUI.n.getValue()).intValue()) {
                        ImageView imageView11 = this.LIZ.i;
                        if (imageView11 != null && imageView11.getVisibility() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C20562315Ri c20562315Ri2 = null;
                        if (!z) {
                            ImageView imageView12 = this.LIZ.i;
                            if (imageView12 != null) {
                                imageView12.setAlpha(0.5f);
                            }
                            ImageView imageView13 = this.LIZ.i;
                            if (imageView13 != null) {
                                ExtensionsKt.visible(imageView13);
                            }
                            FloatWindowUI floatWindowUI2 = this.LIZ;
                            Context context = floatWindowUI2.d;
                            if (context != null) {
                                C15UM c15um = C15UM.LIZ;
                                C15RP c15rp = floatWindowUI2.e;
                                if (c15rp != null && (commentParams = c15rp.LIZ) != null) {
                                    productId = commentParams.getProductId();
                                } else {
                                    productId = null;
                                }
                                c15um.getClass();
                                C15UM.LJIIJ(context, productId, true);
                                C15RP c15rp2 = floatWindowUI2.e;
                                if (c15rp2 != null) {
                                    c20562315Ri = c15rp2.LIZIZ;
                                } else {
                                    c20562315Ri = null;
                                }
                                C15S3.LIZ(c20562315Ri, EventName.SHOW.getEvent(), EntranceType.LIST_IMAGE_SCROLL_TOP.getType(), new LinkedHashMap(), CommentBtmId.FLOAT_TO_TOP.getId(), floatWindowUI2.i, 48);
                            }
                        }
                        ImageView imageView14 = this.LIZ.j;
                        if ((imageView14 == null || imageView14.getVisibility() != 0) && (c20559215Qd = (C20559215Qd) this.LIZ.b.getValue()) != null && c20559215Qd.LIZIZ) {
                            ImageView imageView15 = this.LIZ.j;
                            if (imageView15 != null) {
                                imageView15.setAlpha(0.5f);
                            }
                            ImageView imageView16 = this.LIZ.j;
                            if (imageView16 != null) {
                                ExtensionsKt.visible(imageView16);
                            }
                            FloatWindowUI floatWindowUI3 = this.LIZ;
                            if (floatWindowUI3.d != null) {
                                C15UM c15um2 = C15UM.LIZ;
                                C15RP c15rp3 = floatWindowUI3.e;
                                if (c15rp3 != null && c15rp3.LIZJ()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                String str2 = "pic";
                                if (z2) {
                                    str = "pic";
                                } else {
                                    str = "list";
                                }
                                Context context2 = floatWindowUI3.d;
                                c15um2.getClass();
                                C15UM.LJIILL(context2, str);
                                C15RP c15rp4 = floatWindowUI3.e;
                                if (c15rp4 != null) {
                                    c20562315Ri2 = c15rp4.LIZIZ;
                                }
                                String event = EventName.SHOW.getEvent();
                                String type = EntranceType.LIST_PIC_MODE_SWITCH.getType();
                                Pair[] pairArr = new Pair[1];
                                C15RP c15rp5 = floatWindowUI3.e;
                                if (c15rp5 == null || !c15rp5.LIZJ()) {
                                    str2 = "list";
                                }
                                pairArr[0] = TuplesKt.to("comment_switch_type", str2);
                                C15S3.LIZ(c20562315Ri2, event, type, MapsKt__MapsKt.mutableMapOf(pairArr), CommentBtmId.FLOAT_MULTI_SWITCH.getId(), floatWindowUI3.j, 48);
                            }
                        }
                    }
                    FloatWindowUI floatWindowUI4 = this.LIZ;
                    if (floatWindowUI4.f7097m <= ((Number) floatWindowUI4.n.getValue()).intValue()) {
                        ImageView imageView17 = this.LIZ.i;
                        if ((imageView17 == null || imageView17.getVisibility() != 8) && (imageView9 = this.LIZ.i) != null) {
                            ExtensionsKt.gone(imageView9);
                        }
                        ImageView imageView18 = this.LIZ.j;
                        if ((imageView18 == null || imageView18.getVisibility() != 8) && (imageView10 = this.LIZ.j) != null) {
                            ExtensionsKt.gone(imageView10);
                        }
                        final FloatWindowUI floatWindowUI5 = this.LIZ;
                        View view5 = floatWindowUI5.c;
                        if (view5 != null) {
                            TimonTransmit.android_view_View_post(view5, new Runnable() { // from class: X.15Qe
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view6 = floatWindowUI5.c;
                                    if (view6 != null) {
                                        view6.requestLayout();
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }
        this.b.observe(this, new C506110JmI(new ALambdaS926S0100000_42(this, 62)));
    }

    @Override // X.C15QP
    public final void LIZIZ(int i) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.c;
        if (view != null && (layoutParams = view.getLayoutParams()) != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += i;
            View view2 = this.c;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }
}
