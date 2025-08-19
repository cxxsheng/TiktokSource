package com.ss.android.ugc.aweme.sharer.panelv2;

import X.InterfaceC1084240eDD;
import X.InterfaceC1087550eIY;
import android.os.Bundle;
import com.google.common.collect.Ordering;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class SharePanelConfigV2 {
    public final List<DefaultChannel> LIZ;
    public final List<DefaultChannel> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public int LJ;
    public final SharePackage LJFF;
    public final boolean LJI;
    public final InterfaceC1084240eDD LJII;
    public final InterfaceC1087550eIY LJIIIIZZ;
    public final IImShareCallback LJIIIZ;
    public final Function0<Boolean> LJIIJ;
    public final String LJIIJJI;
    public final PadBubbleDialogAnchorConfig LJIIL;
    public final int LJIILIIL;
    public final Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> LJIILJJIL;
    public final boolean LJIILL;
    public final SharePanelBottomOfTitleViewTag LJIILLIIL;

    public static class Builder {
        public final List<DefaultChannel> LIZ = new ArrayList();
        public final List<DefaultChannel> LIZIZ = new ArrayList();
        public final List<String> LIZJ = new ArrayList();
        public boolean LIZLLL;
        public boolean LJ;
        public final Ordering<DefaultChannel> LJFF;
        public final Ordering<DefaultChannel> LJI;
        public final Function1<? super DefaultChannel, Boolean> LJII;
        public int LJIIIIZZ;
        public SharePackage LJIIIZ;
        public boolean LJIIJ;
        public InterfaceC1084240eDD LJIIJJI;
        public InterfaceC1087550eIY LJIIL;
        public IImShareCallback LJIILIIL;
        public Function0<Boolean> LJIILJJIL;
        public String LJIILL;
        public PadBubbleDialogAnchorConfig LJIILLIIL;
        public int LJIIZILJ;
        public SharePanelBottomOfTitleViewTag LJIJ;
        public Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> LJIJI;
        public boolean LJIJJ;

        public Builder() {
            Ordering<DefaultChannel> orderingFrom = Ordering.from(new Comparator() { // from class: X.030S
                @Override // java.util.Comparator
                public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                    return 0;
                }
            });
            Intrinsics.checkNotNullExpressionValue(orderingFrom, "from(...)");
            this.LJFF = orderingFrom;
            Ordering<DefaultChannel> orderingFrom2 = Ordering.from(new Comparator() { // from class: X.030T
                @Override // java.util.Comparator
                public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                    return 0;
                }
            });
            Intrinsics.checkNotNullExpressionValue(orderingFrom2, "from(...)");
            this.LJI = orderingFrom2;
            this.LJII = AFLambdaS382S0000000_24.get$arr$(135);
            this.LJIIJ = true;
            this.LJIILL = "";
            this.LJIIZILJ = -1;
            this.LJIJ = SharePanelBottomOfTitleViewTag.EMPTY;
        }
    }

    public SharePanelConfigV2(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LJIILLIIL = SharePanelBottomOfTitleViewTag.EMPTY;
        Ordering<DefaultChannel> ordering = builder.LJI;
        List<DefaultChannel> list = builder.LIZ;
        CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) new ALambdaS908S0100000_24(builder, 645));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (hashSet.add(((DefaultChannel) next).key())) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (builder.LJII.invoke(next2).booleanValue()) {
                arrayList2.add(next2);
            }
        }
        List listSortedCopy = ordering.sortedCopy(arrayList2);
        Intrinsics.checkNotNullExpressionValue(listSortedCopy, "sortedCopy(...)");
        this.LIZ = listSortedCopy;
        Ordering<DefaultChannel> ordering2 = builder.LJFF;
        List<DefaultChannel> list2 = builder.LIZIZ;
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = ((ArrayList) list2).iterator();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            if (hashSet2.add(((DefaultChannel) next3).key())) {
                arrayList3.add(next3);
            }
        }
        List listSortedCopy2 = ordering2.sortedCopy(arrayList3);
        Intrinsics.checkNotNullExpressionValue(listSortedCopy2, "sortedCopy(...)");
        this.LIZIZ = listSortedCopy2;
        this.LIZJ = builder.LIZLLL;
        this.LIZLLL = builder.LJ;
        this.LJ = builder.LJIIIIZZ;
        SharePackage sharePackage = builder.LJIIIZ;
        Intrinsics.checkNotNull(sharePackage);
        this.LJFF = sharePackage;
        this.LJI = builder.LJIIJ;
        this.LJII = builder.LJIIJJI;
        this.LJIIIIZZ = builder.LJIIL;
        this.LJIIIZ = builder.LJIILIIL;
        this.LJIIJ = builder.LJIILJJIL;
        this.LJIIJJI = builder.LJIILL;
        this.LJIIL = builder.LJIILLIIL;
        this.LJIILIIL = builder.LJIIZILJ;
        this.LJIILLIIL = builder.LJIJ;
        this.LJIILJJIL = builder.LJIJI;
        this.LJIILL = builder.LJIJJ;
    }
}
