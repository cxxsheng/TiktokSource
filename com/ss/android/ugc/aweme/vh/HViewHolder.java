package com.ss.android.ugc.aweme.vh;

import X.AbstractC1852350yC6;
import X.C0BII;
import X.C1852360yC7;
import X.C1852400yCB;
import X.C1852440yCF;
import X.C1853220yDV;
import X.C963210b40;
import X.InterfaceC1852290yC0;
import X.InterfaceC1852320yC3;
import Y.AComparatorS792S0100000_6;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.vh.HViewHolder;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class HViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC1852320yC3 a;
    public final Iterable<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> b;
    public final TreeMap<C1852440yCF, Set<AbstractC1852350yC6<? extends InterfaceC1852290yC0>>> c;
    public C0BII d;
    public final C1852360yC7 e;

    public final void j2(UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        ((LinkedHashMap) this.e.LIZ).clear();
        boolean z = C963210b40.LIZ;
        if (!C963210b40.LIZ) {
            Set<C1852440yCF> setKeySet = this.c.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            i2(setKeySet, from);
        } else {
            Set<C1852440yCF> setKeySet2 = this.c.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            k2(setKeySet2, from);
        }
    }

    public final void k2(Iterable<? extends C1852440yCF> iterable, UpdateStateFrom updateStateFrom) {
        C0BII c0bii = this.d;
        if (c0bii == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("position = ");
        sb.append(getAdapterPosition());
        sb.append(", groupIds = ");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator<? extends C1852440yCF> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ);
        }
        sb.append(arrayList);
        C1853220yDV.LIZIZ("HViewHolder/render/new", sb.toString(), new ALambdaS155S0400000_36((Iterable) iterable, (Iterable<? extends C1852440yCF>) this, (HViewHolder) updateStateFrom, (UpdateStateFrom) c0bii, (C0BII) 22));
    }

    public final void i2(Iterable<? extends C1852440yCF> iterable, UpdateStateFrom from) {
        C0BII c0bii = this.d;
        if (c0bii == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("position = ");
        sb.append(getAdapterPosition());
        sb.append(", groupIds = ");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator<? extends C1852440yCF> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ);
        }
        sb.append(arrayList);
        C1853220yDV.LIZIZ("HViewHolder/render/first", sb.toString(), new ALambdaS310S0300000_36(this, (HViewHolder) iterable, (Iterable<? extends C1852440yCF>) from, (UpdateStateFrom) 38));
        StringBuilder sb2 = new StringBuilder("position = ");
        sb2.append(getAdapterPosition());
        sb2.append(", groupIds = ");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator<? extends C1852440yCF> it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().LIZ);
        }
        sb2.append(arrayList2);
        C1853220yDV.LIZIZ("HViewHolder/render/second", sb2.toString(), new ALambdaS155S0400000_36(this, (HViewHolder) iterable, (Iterable<? extends C1852440yCF>) c0bii, (C0BII) from, (UpdateStateFrom) 21));
        Iterator<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> it3 = this.b.iterator();
        while (it3.hasNext()) {
            it3.next().getClass();
            Intrinsics.checkNotNullParameter(from, "from");
        }
    }

    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    public final List<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> h2(Iterable<? extends C1852440yCF> iterable, boolean z) {
        List list;
        int iIntValue;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator<? extends C1852440yCF> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().LIZ);
        }
        for (C1852440yCF groupId : iterable) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Set<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> set = this.c.get(groupId);
            if (set != null && (list = CollectionsKt___CollectionsKt.toList(set)) != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (true) {
                    iIntValue = -1;
                    if (!it2.hasNext()) {
                        break;
                    }
                    AbstractC1852350yC6 abstractC1852350yC6 = (AbstractC1852350yC6) it2.next();
                    if (abstractC1852350yC6.LJJLL(this.d)) {
                        C1852400yCB c1852400yCB = abstractC1852350yC6.LJIIIZ;
                        if (c1852400yCB == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("config");
                            c1852400yCB = null;
                        }
                        iIntValue = c1852400yCB.LIZIZ.LIZ;
                    }
                    arrayList3.add(Integer.valueOf(iIntValue));
                }
                Integer num = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) arrayList3);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = list.iterator();
                int i = 0;
                int i2 = 0;
                while (true) {
                    ?? r3 = 1;
                    if (!it3.hasNext()) {
                        break;
                    }
                    int i3 = i2 + 1;
                    AbstractC1852350yC6 abstractC1852350yC62 = (AbstractC1852350yC6) it3.next();
                    if (iIntValue <= 0 || ((Number) arrayList3.get(i2)).intValue() != iIntValue) {
                        r3 = 0;
                    }
                    i += r3;
                    abstractC1852350yC62.LJIIIIZZ = r3;
                    if (r3 != 0) {
                        arrayList4.add(abstractC1852350yC62);
                    } else {
                        arrayList.add(abstractC1852350yC62);
                    }
                    i2 = i3;
                }
                arrayList.addAll(arrayList4);
                if (i > 1) {
                    String msg = "compute component visibleCount: " + i + " is bigger than 1, groupId: " + groupId.LIZ;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }
            } else {
                String msg2 = "groupId: " + groupId + " not found";
                Intrinsics.checkNotNullParameter(msg2, "msg");
                return null;
            }
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HViewHolder(ViewGroup parent, View itemView, InterfaceC1852320yC3 outerProvider, Iterable<? extends AbstractC1852350yC6<? extends InterfaceC1852290yC0>> componentList) {
        super(itemView);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(outerProvider, "outerProvider");
        Intrinsics.checkNotNullParameter(componentList, "componentList");
        this.a = outerProvider;
        this.b = componentList;
        this.c = new TreeMap<>(new AComparatorS792S0100000_6(AFLambdaS449S0000000_36.get$arr$(47), 1));
        this.e = new C1852360yC7();
        C1853220yDV.LIZIZ("HViewHolder/create/install", "", new ALambdaS310S0300000_36(this, parent, itemView, 37));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new DebounceOnClickListener() { // from class: X.0BMy
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                HViewHolder hViewHolder = this.a;
                for (AbstractC1852350yC6<? extends InterfaceC1852290yC0> abstractC1852350yC6 : hViewHolder.b) {
                    if (abstractC1852350yC6.LJIIIIZZ) {
                        abstractC1852350yC6.LJJLIIIJLJLI(hViewHolder.d);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.0BIH
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0BIH.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0BIH c0bih, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0bih.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vh.HViewHolder$3", "com_ss_android_ugc_aweme_vh_HViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                HViewHolder hViewHolder = c0bih.a;
                for (AbstractC1852350yC6<? extends InterfaceC1852290yC0> abstractC1852350yC6 : hViewHolder.b) {
                    if (abstractC1852350yC6.LJIIIIZZ) {
                        abstractC1852350yC6.LJJLIL(hViewHolder.d);
                    }
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
