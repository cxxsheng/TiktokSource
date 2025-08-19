package com.ss.android.ugc.aweme.lvideo.theater.block;

import X.C09HI;
import X.C09L0;
import X.C0XNL;
import X.C19405010pB;
import X.C1B93;
import X.C1B9A;
import X.C2393409Jh;
import X.C2394109Jo;
import X.C945360abD;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Range;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.lvideo.theater.block.HotBlock;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.PayInfo;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public final class HotBlock extends C09L0 implements C1B93 {
    public final Function1<String, Unit> e;
    public final C2393409Jh f;
    public BlockBeanInfo g;
    public final DuxTextView h;
    public final HotGridView i;
    public final Lazy j;
    public String k;
    public final List<OIDisplayListener> l;

    @Override // X.C1B93
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        return C945360abD.LIZ(this);
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        String blockId;
        BlockBeanInfo blockBeanInfo = this.g;
        if (blockBeanInfo == null || (blockId = blockBeanInfo.getBlockId()) == null) {
            return "";
        }
        return blockId;
    }

    public final C09HI h2() {
        return (C09HI) this.j.getValue();
    }

    /* loaded from: classes23.dex */
    public static final class HotGridView extends GridView {
        @Override // android.widget.AbsListView, android.view.View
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.blo.HotBlock$HotGridView", "com_ss_android_ugc_aweme_lvideo_theater_block_HotBlock$HotGridView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HotGridView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        }
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        String blockId;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        Function1<String, Unit> function1 = this.e;
        BlockBeanInfo blockBeanInfo = this.g;
        if (blockBeanInfo == null || (blockId = blockBeanInfo.getBlockId()) == null) {
            blockId = "";
        }
        function1.invoke(blockId);
    }

    public static final class HotViewHolder {
        public final Fragment LIZ;
        public final View LIZIZ;
        public final Lazy LIZJ;
        public BlockItem LIZLLL;
        public String LJ;
        public int LJFF;
        public final DuxTextView LJI;
        public final DuxTextView LJII;
        public final DuxTextView LJIIIIZZ;
        public final DuxTextView LJIIIZ;
        public final RemoteImageView LJIIJ;

        public HotViewHolder(Fragment fragment, View itemView) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.LIZ = fragment;
            this.LIZIZ = itemView;
            this.LIZJ = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 516), (Function0<Unit>) 939), null);
            this.LJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kru);
            this.LJII = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.krw);
            this.LJIIIIZZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.krs);
            this.LJIIIZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.krv);
            this.LJIIJ = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.krt);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HotBlock(Fragment fragment, ViewGroup parent, Function1<? super String, Unit> onFocused) {
        super(C19405010pB.LIZJ(R.layout.__res_0x7f0d2384, parent));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onFocused, "onFocused");
        this.e = onFocused;
        C2393409Jh c2393409Jh = new C2393409Jh(fragment);
        this.f = c2393409Jh;
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ksv);
        HotGridView hotGridView = (HotGridView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.krx);
        hotGridView.setAdapter((ListAdapter) c2393409Jh);
        this.i = hotGridView;
        this.j = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 517), (Function0<Unit>) 940), null);
        final int i = 0;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C2394109Jo[]{new C2394109Jo(0.0f, 0.0f, 0.33f, 0.5f), new C2394109Jo(0.33f, 0.0f, 0.67f, 0.5f), new C2394109Jo(0.66f, 0.0f, 1.0f, 0.5f), new C2394109Jo(0.0f, 0.5f, 0.33f, 1.0f), new C2394109Jo(0.33f, 0.5f, 0.67f, 1.0f), new C2394109Jo(0.67f, 0.5f, 1.0f, 1.0f)});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (Object obj : listListOf) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final C2394109Jo c2394109Jo = (C2394109Jo) obj;
            arrayList.add(new OIDisplayListener() { // from class: X.09Jk
                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final float getInvisiblePercentThrottle() {
                    return 0.0f;
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final float getVisiblePercentThrottle() {
                    return 0.01f;
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final float displayOffsetPercentB() {
                    return c2394109Jo.LIZLLL;
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final float displayOffsetPercentL() {
                    return c2394109Jo.LIZ;
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final float displayOffsetPercentR() {
                    return c2394109Jo.LIZJ;
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final float displayOffsetPercentT() {
                    return c2394109Jo.LIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final View getDisplaySensitiveView() {
                    HotBlock.HotGridView hotGridView2 = this.a.i;
                    Intrinsics.checkNotNullExpressionValue(hotGridView2, "access$getMGridView$p(...)");
                    return hotGridView2;
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final String getDisplayItemKey() {
                    BlockItem blockItem;
                    String albumId;
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.a.f.b, i);
                    if (!(orNull instanceof BlockItem) || (blockItem = (BlockItem) orNull) == null || (albumId = blockItem.getAlbumId()) == null) {
                        return String.valueOf(hashCode());
                    }
                    return albumId;
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final void onCardGone(CardContextState contextState) {
                    Intrinsics.checkNotNullParameter(contextState, "contextState");
                    CollectionsKt___CollectionsKt.getOrNull(this.a.f.b, i);
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final void onCardDisplayRange(CardContextState cardContextState, Range<Float> range) {
                    C829960WaN.LIZJ(cardContextState, range);
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final void onCardInvisiblePercent(CardContextState contextState, float f) {
                    Intrinsics.checkNotNullParameter(contextState, "contextState");
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final void onCardVisiblePercent(CardContextState contextState, float f) {
                    Intrinsics.checkNotNullParameter(contextState, "contextState");
                }

                @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
                    BlockItem blockItem;
                    String str;
                    Integer numValueOf;
                    String str2;
                    Integer numValueOf2;
                    PayInfo payInfo;
                    Intrinsics.checkNotNullParameter(contextState, "contextState");
                    Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.a.f.b, i);
                    if ((orNull instanceof BlockItem) && (blockItem = (BlockItem) orNull) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hot");
                        String albumId = blockItem.getAlbumId();
                        if (albumId == null) {
                            albumId = String.valueOf(hashCode());
                        }
                        sb.append(albumId);
                        String strRelease = StringBuilderCache.release(sb);
                        if (this.a.h2().al1(strRelease)) {
                            this.a.h2().bl1(strRelease);
                            TrackUtils.Module module = TrackUtils.Module.Hot;
                            HotBlock hotBlock = this.a;
                            String str3 = hotBlock.k;
                            String str4 = hotBlock.h2().g;
                            String str5 = this.a.h2().h;
                            String title = blockItem.getTitle();
                            AlbumInfoStruct albumInfo = blockItem.getAlbumInfo();
                            if (albumInfo != null) {
                                str = albumInfo.awemeId;
                            } else {
                                str = null;
                            }
                            AlbumInfoStruct albumInfo2 = blockItem.getAlbumInfo();
                            if (albumInfo2 != null) {
                                numValueOf = Integer.valueOf(albumInfo2.groupSource);
                            } else {
                                numValueOf = null;
                            }
                            AlbumInfoStruct albumInfo3 = blockItem.getAlbumInfo();
                            if (albumInfo3 != null) {
                                str2 = albumInfo3.albumId;
                            } else {
                                str2 = null;
                            }
                            AlbumInfoStruct albumInfo4 = blockItem.getAlbumInfo();
                            if (albumInfo4 != null) {
                                numValueOf2 = Integer.valueOf(albumInfo4.label);
                            } else {
                                numValueOf2 = null;
                            }
                            String str6 = this.a.h2().a;
                            int i3 = i + 1;
                            String blockId = blockItem.getBlockId();
                            String str7 = this.a.h2().b;
                            String str8 = this.a.h2().c;
                            String str9 = this.a.h2().d;
                            String str10 = this.a.h2().e;
                            AlbumInfoStruct albumInfo5 = blockItem.getAlbumInfo();
                            if (albumInfo5 != null) {
                                payInfo = albumInfo5.payInfo;
                            } else {
                                payInfo = null;
                            }
                            TrackUtils.LJIIJ(module, null, str4, str5, title, false, str, numValueOf, null, str2, null, numValueOf2, str3, str6, Integer.valueOf(i3), blockId, str7, str8, str9, str10, payInfo, null, null, 12585506);
                        }
                    }
                }
            });
            i = i2;
        }
        this.l = arrayList;
    }
}
