package com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.presenter;

import X.AbstractC1208900hSH;
import X.C1200500hEj;
import X.C1203120hIx;
import X.C1208690hRw;
import X.C1208850hSC;
import X.C1208870hSE;
import X.C301600zT;
import X.C901220ZGz;
import X.C938603ev;
import X.InterfaceC1207940hQj;
import X.InterfaceC1208040hQt;
import X.InterfaceC1208200hR9;
import X.InterfaceC1208540hRh;
import X.InterfaceC1208750hS2;
import Y.ACListenerS17S0400000_26;
import Y.ACListenerS27S0300000_26;
import android.graphics.PorterDuff;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.OperationLikeState;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.presenter.AiOperationHandlePresenter;
import com.ss.android.ugc.aweme.search.module.OperationType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class AiOperationHandlePresenter<S> extends AbstractC1208900hSH<S, C1208870hSE, C1208690hRw> implements InterfaceC1207940hQj, InterfaceC1208040hQt {
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11997m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    /* JADX WARN: Multi-variable type inference failed */
    public final String V() {
        String str;
        C1208870hSE c1208870hSE = (C1208870hSE) this.b;
        if (c1208870hSE == null || (str = c1208870hSE.a) == null) {
            return "";
        }
        return str;
    }

    public final ImageView W() {
        return (ImageView) this.f.getValue();
    }

    public final SmartImageView X() {
        return (SmartImageView) this.h.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1208870hSE c1208870hSE;
        String strRelease;
        super.onUnBind();
        T t2 = this.b;
        C1208870hSE c1208870hSE2 = (C1208870hSE) t2;
        if (c1208870hSE2 != null && (c1208870hSE = (C1208870hSE) t2) != null && (strRelease = c1208870hSE.a) != null) {
            if (((C1208690hRw) this.e).d) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("_canvas");
                strRelease = StringBuilderCache.release(sb);
            }
            InterfaceC1208200hR9 interfaceC1208200hR9 = c1208870hSE2.c;
            if (interfaceC1208200hR9 != null) {
                interfaceC1208200hR9.LJI(strRelease, this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(ImageView imageView) {
        InterfaceC1208200hR9 interfaceC1208200hR9;
        C1208850hSC c1208850hSCLIZIZ;
        Integer num;
        C1208870hSE c1208870hSE = (C1208870hSE) this.b;
        if (c1208870hSE != null && (interfaceC1208200hR9 = c1208870hSE.c) != null && (c1208850hSCLIZIZ = interfaceC1208200hR9.LIZIZ()) != null && (num = c1208850hSCLIZIZ.LIZ) != null) {
            if (imageView != null) {
                imageView.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
            }
        } else {
            if (imageView == null) {
                return;
            }
            imageView.clearColorFilter();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1207940hQj
    public final void LLLLL(OperationLikeState likeState) {
        InterfaceC1208200hR9 interfaceC1208200hR9;
        Intrinsics.checkNotNullParameter(likeState, "likeState");
        C1208870hSE c1208870hSE = (C1208870hSE) this.b;
        if (c1208870hSE != null && (interfaceC1208200hR9 = c1208870hSE.c) != null) {
            String strRelease = c1208870hSE.a;
            if (strRelease == null) {
                strRelease = "";
            }
            if (((C1208690hRw) this.e).d) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("_canvas");
                strRelease = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Handler: onLikeStateChange, state=");
            sb2.append(likeState);
            sb2.append(", identity=");
            sb2.append(V());
            C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb2));
            C1208850hSC c1208850hSCLIZIZ = interfaceC1208200hR9.LIZIZ();
            if (likeState == OperationLikeState.DISLIKE) {
                ImageView imageViewW = W();
                if (imageViewW != null) {
                    imageViewW.clearColorFilter();
                }
            } else {
                Y(W());
            }
            ImageView imageViewW2 = W();
            if (imageViewW2 != null) {
                imageViewW2.setImageResource(c1208850hSCLIZIZ.LIZJ(interfaceC1208200hR9.LJFF(strRelease), strRelease));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1208040hQt
    public final void LLZLLIL(boolean z) {
        InterfaceC1208200hR9 interfaceC1208200hR9;
        C1208870hSE c1208870hSE = (C1208870hSE) this.b;
        if (c1208870hSE != null && (interfaceC1208200hR9 = c1208870hSE.c) != null) {
            String str = c1208870hSE.a;
            if (str == null) {
                str = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Handler: onVoiceStateChange, isPlaying=");
            sb.append(z);
            sb.append(", identity=");
            sb.append(V());
            C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb));
            C1208850hSC c1208850hSCLIZIZ = interfaceC1208200hR9.LIZIZ();
            if (interfaceC1208200hR9.LJIIIIZZ(str)) {
                SmartImageView smartImageViewX = X();
                if (smartImageViewX != null) {
                    smartImageViewX.clearColorFilter();
                    FrescoHelper.LIZ(smartImageViewX, c1208850hSCLIZIZ.LJI(str).toString());
                    return;
                }
                return;
            }
            Y(X());
            SmartImageView smartImageViewX2 = X();
            if (smartImageViewX2 == null) {
                return;
            }
            c1208850hSCLIZIZ.getClass();
            smartImageViewX2.setImageResource(R.drawable.__res_0x7f085342);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v115, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter
    public final void U(Object obj) {
        View view;
        int left;
        View view2;
        int i;
        Set<OperationType> set;
        int i2;
        Set<OperationType> set2;
        int i3;
        Set<OperationType> set3;
        int i4;
        Set<OperationType> set4;
        int i5;
        Set<OperationType> set5;
        InterfaceC1208200hR9 interfaceC1208200hR9;
        C1208850hSC c1208850hSCLIZIZ;
        Integer num;
        TextPaint paint;
        TextPaint paint2;
        String strRelease;
        C1208870hSE moduleModel = (C1208870hSE) obj;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        InterfaceC1208200hR9 interfaceC1208200hR92 = moduleModel.c;
        if (interfaceC1208200hR92 != null) {
            String str = moduleModel.a;
            if (((C1208690hRw) this.e).d) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_canvas");
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = str;
            }
            C1208850hSC c1208850hSCLIZIZ2 = interfaceC1208200hR92.LIZIZ();
            OperationLikeState operationLikeStateLJFF = interfaceC1208200hR92.LJFF(strRelease);
            if (operationLikeStateLJFF == OperationLikeState.DISLIKE) {
                ImageView imageViewW = W();
                if (imageViewW != null) {
                    imageViewW.clearColorFilter();
                }
            } else {
                Y(W());
            }
            ImageView imageViewW2 = W();
            if (imageViewW2 != null) {
                imageViewW2.setImageResource(c1208850hSCLIZIZ2.LIZJ(operationLikeStateLJFF, str));
            }
            Y((ImageView) this.g.getValue());
            ImageView imageView = (ImageView) this.g.getValue();
            if (imageView != null) {
                c1208850hSCLIZIZ2.LIZ(str);
                imageView.setImageResource(R.drawable.__res_0x7f085330);
            }
            if (interfaceC1208200hR92.LJIIIIZZ(str)) {
                SmartImageView smartImageViewX = X();
                if (smartImageViewX != null) {
                    smartImageViewX.clearColorFilter();
                }
                FrescoHelper.LIZ(X(), c1208850hSCLIZIZ2.LJI(str).toString());
            } else {
                Y(X());
                SmartImageView smartImageViewX2 = X();
                if (smartImageViewX2 != null) {
                    c1208850hSCLIZIZ2.LJFF(str);
                    smartImageViewX2.setImageResource(R.drawable.__res_0x7f085342);
                }
            }
            Y((ImageView) this.i.getValue());
            ImageView imageView2 = (ImageView) this.i.getValue();
            if (imageView2 != null) {
                c1208850hSCLIZIZ2.LJ(str);
                imageView2.setImageResource(R.drawable.__res_0x7f08533f);
            }
            Y((ImageView) this.j.getValue());
            ImageView imageView3 = (ImageView) this.j.getValue();
            if (imageView3 != null) {
                c1208850hSCLIZIZ2.LIZLLL(str);
                imageView3.setImageResource(R.drawable.__res_0x7f08533d);
            }
            Y((ImageView) this.o.getValue());
            ImageView imageView4 = (ImageView) this.o.getValue();
            if (imageView4 != null) {
                c1208850hSCLIZIZ2.LIZIZ(str);
                imageView4.setImageResource(R.drawable.__res_0x7f085332);
            }
            Y((ImageView) this.r.getValue());
            Y((ImageView) this.l.getValue());
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = moduleModel.a;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = objectRef.element;
        if (((C1208690hRw) this.e).d) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) objectRef2.element);
            sb2.append("_canvas");
            objectRef2.element = StringBuilderCache.release(sb2);
        }
        ImageView imageViewW3 = W();
        if (imageViewW3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageViewW3, new ACListenerS17S0400000_26(objectRef, moduleModel, objectRef2, this, 1));
        }
        View view3 = (View) this.g.getValue();
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS27S0300000_26(moduleModel, (AiOperationHandlePresenter) this, objectRef, 6));
        }
        SmartImageView smartImageViewX3 = X();
        if (smartImageViewX3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageViewX3, new ACListenerS27S0300000_26(moduleModel, (AiOperationHandlePresenter) this, objectRef, 7));
        }
        View view4 = (View) this.i.getValue();
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS27S0300000_26(moduleModel, (AiOperationHandlePresenter) this, objectRef, 8));
        }
        View view5 = (View) this.j.getValue();
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS27S0300000_26(moduleModel, (AiOperationHandlePresenter) this, objectRef, 9));
        }
        TextView textView = (TextView) this.f11997m.getValue();
        if (textView != null) {
            textView.setText(C301600zT.LIZ);
        }
        View view6 = (View) this.k.getValue();
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS27S0300000_26(moduleModel, (AiOperationHandlePresenter) this, objectRef, 10));
        }
        View view7 = (View) this.n.getValue();
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS27S0300000_26(moduleModel, (AiOperationHandlePresenter) this, objectRef, 11));
        }
        View view8 = (View) this.r.getValue();
        if (view8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS27S0300000_26(moduleModel, (AiOperationHandlePresenter) this, objectRef, 12));
        }
        TextView textView2 = (TextView) this.f11997m.getValue();
        if (textView2 != null && (paint2 = textView2.getPaint()) != null) {
            paint2.setFakeBoldText(true);
        }
        TextView textView3 = (TextView) this.p.getValue();
        if (textView3 != null && (paint = textView3.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        C1208870hSE c1208870hSE = (C1208870hSE) this.b;
        if (c1208870hSE != null && (interfaceC1208200hR9 = c1208870hSE.c) != null && (c1208850hSCLIZIZ = interfaceC1208200hR9.LIZIZ()) != null && (num = c1208850hSCLIZIZ.LIZ) != null) {
            int iIntValue = num.intValue();
            TextView textView4 = (TextView) this.f11997m.getValue();
            if (textView4 != null) {
                textView4.setTextColor(iIntValue);
            }
        }
        String strRelease2 = moduleModel.a;
        if (((C1208690hRw) this.e).d) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append("_canvas");
            strRelease2 = StringBuilderCache.release(sb3);
        }
        InterfaceC1208200hR9 interfaceC1208200hR93 = moduleModel.c;
        if (interfaceC1208200hR93 != null) {
            interfaceC1208200hR93.LJ(strRelease2, this);
        }
        InterfaceC1208200hR9 interfaceC1208200hR94 = moduleModel.c;
        if (interfaceC1208200hR94 != null) {
            interfaceC1208200hR94.LIZ(strRelease2, this);
        }
        SmartImageView smartImageViewX4 = X();
        int right = 0;
        if (smartImageViewX4 != null) {
            C1208870hSE c1208870hSE2 = (C1208870hSE) this.b;
            if (c1208870hSE2 != null && (set5 = c1208870hSE2.e) != null && set5.contains(OperationType.VOICE)) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            smartImageViewX4.setVisibility(i5);
        }
        ImageView imageView5 = (ImageView) this.i.getValue();
        if (imageView5 != null) {
            C1208870hSE c1208870hSE3 = (C1208870hSE) this.b;
            if (c1208870hSE3 != null && (set4 = c1208870hSE3.e) != null && set4.contains(OperationType.SHARE)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            imageView5.setVisibility(i4);
        }
        View view9 = (View) this.k.getValue();
        if (view9 != null) {
            C1208870hSE c1208870hSE4 = (C1208870hSE) this.b;
            if (c1208870hSE4 != null && (set3 = c1208870hSE4.e) != null && set3.contains(OperationType.SHARE)) {
                i3 = 4;
            } else {
                i3 = 0;
            }
            view9.setVisibility(i3);
        }
        View view10 = (View) this.n.getValue();
        if (view10 != null) {
            C1208870hSE c1208870hSE5 = (C1208870hSE) this.b;
            if (c1208870hSE5 != null && (set2 = c1208870hSE5.e) != null && set2.contains(OperationType.DEEP_RE_ANSWER)) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            view10.setVisibility(i2);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Handler: AiShareEnable=");
        sb4.append(C901220ZGz.LIZ);
        sb4.append(", AiVoiceEnable=");
        sb4.append(C1203120hIx.LIZ);
        sb4.append(", identity=");
        sb4.append(V());
        C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb4));
        ImageView imageView6 = (ImageView) this.r.getValue();
        if (imageView6 != null) {
            C1208870hSE c1208870hSE6 = (C1208870hSE) this.b;
            if (c1208870hSE6 != null && (set = c1208870hSE6.e) != null && set.contains(OperationType.DOWNLOAD)) {
                i = 8;
            } else {
                i = 0;
            }
            imageView6.setVisibility(i);
        }
        View view11 = (View) this.n.getValue();
        if (view11 != null && view11.getVisibility() == 0 && (view = (View) this.k.getValue()) != null && view.getVisibility() == 0) {
            View view12 = (View) this.n.getValue();
            if (view12 != null) {
                left = view12.getLeft();
            } else {
                left = 0;
            }
            View view13 = (View) this.q.getValue();
            if (view13 != null) {
                right = view13.getRight();
            }
            if (left - right < ((int) C938603ev.LIZ(20)) && (view2 = (View) this.p.getValue()) != null) {
                view2.setVisibility(8);
            }
        }
        View view14 = (View) this.k.getValue();
        if (view14 != null) {
            TimonTransmit.android_view_View_post(view14, new Runnable(this) { // from class: X.0hSF
                public CallbackRunnable _d_p;
                public final /* synthetic */ AiOperationHandlePresenter<Object> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int iIntValue2;
                    int iIntValue3;
                    View view15;
                    Pair<Integer, Integer> pairLIZJ;
                    Pair<Integer, Integer> pairLIZJ2;
                    View view16 = (View) this.a.k.getValue();
                    int width = 0;
                    if (view16 != null && (pairLIZJ2 = ViewUtilsKt.LIZJ(view16)) != null) {
                        iIntValue2 = pairLIZJ2.getFirst().intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    SmartImageView smartImageViewX5 = this.a.X();
                    if (smartImageViewX5 != null && (pairLIZJ = ViewUtilsKt.LIZJ(smartImageViewX5)) != null) {
                        iIntValue3 = pairLIZJ.getFirst().intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    SmartImageView smartImageViewX6 = this.a.X();
                    if (smartImageViewX6 != null) {
                        width = smartImageViewX6.getWidth();
                    }
                    if (iIntValue2 <= iIntValue3 + width && (view15 = (View) this.a.f11997m.getValue()) != null) {
                        view15.setVisibility(8);
                    }
                }
            });
        }
        InterfaceC1208540hRh interfaceC1208540hRh = moduleModel.k;
        if (interfaceC1208540hRh != null) {
            interfaceC1208540hRh.LJFF(moduleModel.l);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiOperationHandlePresenter(InterfaceC1208750hS2<S, C1208870hSE> modelProvider, C1208690hRw config) {
        super(modelProvider, config);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 485));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 483));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 490));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 489));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 488));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 492));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 487));
        this.f11997m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 495));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 491));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 484));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 494));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 493));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiOperationHandlePresenter) this, 486));
    }
}
