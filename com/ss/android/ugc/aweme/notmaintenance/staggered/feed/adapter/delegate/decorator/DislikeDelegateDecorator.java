package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.delegate.decorator;

import X.AbstractC1017750cTy;
import X.AbstractC1018060cUT;
import X.AbstractC1018070cUU;
import X.C1018030cUQ;
import X.C1477205jb;
import X.C1477505je;
import X.C1477805jh;
import X.InterfaceC13396055z;
import X.InterfaceC926570a6u;
import X.InterfaceC926580a6v;
import Y.AObjectS142S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.TabChangeService;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DislikeDelegateDecorator extends AbstractC1018060cUT {
    public static final /* synthetic */ int LJFF = 0;
    public final AbstractC1018070cUU<List<Aweme>> LIZ;
    public final AbstractC1017750cTy LIZIZ;
    public final InterfaceC13396055z LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public DislikeDelegateDecorator(C1018030cUQ builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        AbstractC1018070cUU<List<Aweme>> abstractC1018070cUU = builder.LIZ;
        if (abstractC1018070cUU == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originDelegate");
            abstractC1018070cUU = null;
        }
        AbstractC1017750cTy abstractC1017750cTy = builder.LIZIZ;
        InterfaceC13396055z interfaceC13396055z = builder.LIZJ;
        int i = builder.LIZLLL;
        String str = builder.LJ;
        this.LIZ = abstractC1018070cUU;
        this.LIZIZ = abstractC1017750cTy;
        this.LIZJ = interfaceC13396055z;
        this.LIZLLL = i;
        this.LJ = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
        RecyclerView recyclerView;
        InterfaceC926580a6v interfaceC926580a6v;
        Intrinsics.checkNotNullParameter(parent, "parent");
        AbstractC1018070cUU<List<Aweme>> abstractC1018070cUU = this.LIZ;
        abstractC1018070cUU.getClass();
        RecyclerView.ViewHolder viewHolderLIZJ = abstractC1018070cUU.LIZJ(parent);
        Intrinsics.checkNotNullExpressionValue(viewHolderLIZJ, "onCreateViewHolder(...)");
        if (viewHolderLIZJ.itemView instanceof FrameLayout) {
            ALambdaS475S0200000_2 aLambdaS475S0200000_2 = new ALambdaS475S0200000_2(viewHolderLIZJ, this, 43);
            C1477505je c1477505je = new C1477505je();
            aLambdaS475S0200000_2.invoke(c1477505je);
            final C1477205jb c1477205jb = new C1477205jb(c1477505je);
            if ((viewHolderLIZJ instanceof InterfaceC926580a6v) && (interfaceC926580a6v = (InterfaceC926580a6v) viewHolderLIZJ) != null) {
                interfaceC926580a6v.H1(c1477205jb);
            }
            View view = viewHolderLIZJ.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
            ViewGroup hostView = (ViewGroup) view;
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            hostView.addView(c1477205jb.h, new FrameLayout.LayoutParams(-1, -1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(hostView, new View.OnLongClickListener() { // from class: X.055w
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC13393055w.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13393055w viewOnLongClickListenerC13393055w, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13393055w.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.del.decorator.NearbyVHDislikeImpl$attachToHost$1$1", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_delegate_decorator_NearbyVHDislikeImpl$attachToHost$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    InterfaceC13396055z interfaceC13396055z = c1477205jb.d;
                    if (interfaceC13396055z != null) {
                        interfaceC13396055z.LJLJL();
                    }
                    Boolean boolValueOf = Boolean.valueOf(c1477205jb.LIZIZ());
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            Context context = c1477205jb.a;
            if (context instanceof FragmentActivity) {
                C1477805jh.LIZ((FragmentActivity) context).a.observe((LifecycleOwner) c1477205jb.a, new AObjectS142S0100000_2(c1477205jb, 91));
            }
            if (c1477205jb.h.getContext() instanceof FragmentActivity) {
                TabChangeService tabChangeServiceLIZJ = TabChangeServiceImpl.LIZJ();
                Context context2 = c1477205jb.h.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                tabChangeServiceLIZJ.LIZ((FragmentActivity) context2).x7(c1477205jb);
            }
            AbstractC1017750cTy abstractC1017750cTy = this.LIZIZ;
            if (abstractC1017750cTy != null && (recyclerView = abstractC1017750cTy.e) != null) {
                recyclerView.addOnItemTouchListener(c1477205jb.q);
            }
        }
        return viewHolderLIZJ;
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object items) {
        Intrinsics.checkNotNullParameter(items, "items");
        AbstractC1018070cUU<List<Aweme>> abstractC1018070cUU = this.LIZ;
        abstractC1018070cUU.getClass();
        Intrinsics.checkNotNull(items);
        return abstractC1018070cUU.LIZ(i, items);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1018070cUU, X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payload) {
        InterfaceC926570a6u interfaceC926570a6u;
        Room room;
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if ((holder instanceof InterfaceC926580a6v) && (interfaceC926570a6u = (InterfaceC926570a6u) holder) != null) {
            Aweme aweme = (Aweme) items.get(i);
            interfaceC926570a6u.LLLILZ();
            interfaceC926570a6u.U0(aweme);
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                interfaceC926570a6u.LLJZ(room);
            }
        }
        AbstractC1018070cUU<List<Aweme>> abstractC1018070cUU = this.LIZ;
        abstractC1018070cUU.getClass();
        Intrinsics.checkNotNull(items);
        abstractC1018070cUU.LIZIZ(i, holder, items, payload);
    }
}
