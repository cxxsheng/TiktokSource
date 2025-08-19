package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C981240bX5;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2EnterIdHandlerComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2EnterIdHandlerComponentFactory LIZJ() {
        return new NearbyC2EnterIdHandlerComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2EnterIdHandlerComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return C981240bX5.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        if (nearbyC2Context.getPageType() == NearbyPageType.TAB_GROUP_BUY) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(final InterfaceC973680bKt nearbyC2Context, final InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new AbstractC981210bX2(nearbyC2Context, pageAbility) { // from class: X.0bXA
            public String i;
            public final NearbyC2BaseFragment j;

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onPause() {
                Boolean boolValueOf;
                InterfaceC981300bXB interfaceC981300bXB;
                InterfaceC981300bXB interfaceC981300bXB2;
                InterfaceC981300bXB interfaceC981300bXB3;
                super.onPause();
                NearbyC2BaseFragment nearbyC2BaseFragment = this.j;
                if (nearbyC2BaseFragment != null && (interfaceC981300bXB3 = (InterfaceC981300bXB) nearbyC2BaseFragment.nM(InterfaceC981300bXB.class)) != null && !interfaceC981300bXB3.Gm()) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    List arrayList = (List) ((LinkedHashMap) C993640br5.LIZIZ).get("a2552.b735718.c0.d0");
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    C981320bXD c981320bXD = (C981320bXD) CollectionsKt___CollectionsKt.firstOrNull(arrayList);
                    if (c981320bXD != null) {
                        c981320bXD.LIZIZ = string;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setFrozenTag 写入FrozenTag ==");
                    sb.append(string);
                    sb.append(" -  ");
                    sb.append(arrayList);
                    C981310bXC.LIZ(StringBuilderCache.release(sb));
                    this.i = string;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(hashCode());
                sb2.append(" == on pause 暂停设置 ");
                NearbyC2BaseFragment nearbyC2BaseFragment2 = this.j;
                if (nearbyC2BaseFragment2 != null && (interfaceC981300bXB2 = (InterfaceC981300bXB) nearbyC2BaseFragment2.nM(InterfaceC981300bXB.class)) != null) {
                    boolValueOf = Boolean.valueOf(interfaceC981300bXB2.Gm());
                } else {
                    boolValueOf = null;
                }
                sb2.append(boolValueOf);
                sb2.append(" === ");
                sb2.append(this.i);
                C981310bXC.LIZ(StringBuilderCache.release(sb2));
                NearbyC2BaseFragment nearbyC2BaseFragment3 = this.j;
                if (nearbyC2BaseFragment3 != null && (interfaceC981300bXB = (InterfaceC981300bXB) nearbyC2BaseFragment3.nM(InterfaceC981300bXB.class)) != null) {
                    interfaceC981300bXB.ND0(false);
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onResume() {
                Boolean boolValueOf;
                Object next;
                InterfaceC981300bXB interfaceC981300bXB;
                super.onResume();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(hashCode());
                sb.append(" on resume 启动 ");
                NearbyC2BaseFragment nearbyC2BaseFragment = this.j;
                if (nearbyC2BaseFragment != null && (interfaceC981300bXB = (InterfaceC981300bXB) nearbyC2BaseFragment.nM(InterfaceC981300bXB.class)) != null) {
                    boolValueOf = Boolean.valueOf(interfaceC981300bXB.Gm());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(" === ");
                sb.append(this.i);
                C981310bXC.LIZ(StringBuilderCache.release(sb));
                String str = this.i;
                if (str != null) {
                    Iterable arrayList = (List) ((LinkedHashMap) C993640br5.LIZIZ).get("a2552.b735718.c0.d0");
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C981320bXD) next).LIZIZ, str)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C981320bXD c981320bXD = (C981320bXD) next;
                    if (c981320bXD != null) {
                        c981320bXD.LIZIZ = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setFrozenTag 置空FrozenTag == ");
                    sb2.append(str);
                    sb2.append(" -  ");
                    sb2.append(arrayList);
                    C981310bXC.LIZ(StringBuilderCache.release(sb2));
                    this.i = null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                NearbyC2BaseFragment nearbyC2BaseFragment;
                super(nearbyC2Context, pageAbility);
                Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
                Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
                C1B2O fragment = nearbyC2Context.getFragment();
                if (fragment instanceof NearbyC2BaseFragment) {
                    nearbyC2BaseFragment = (NearbyC2BaseFragment) fragment;
                } else {
                    nearbyC2BaseFragment = null;
                }
                this.j = nearbyC2BaseFragment;
            }
        };
    }
}
