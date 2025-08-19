package com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage;

import X.C1217680hgR;
import X.C1217700hgT;
import X.C1217710hgU;
import X.C1217760hgZ;
import android.app.Activity;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VisualSearchDetailTopBarPictureConfigExp;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VisualSearchDetailTopBarScanConfigExp;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VisualSearchDetailTopBarShootConfigExp;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.VisualSearchStructV3;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class VisualSearchBarBtn {
    public final Activity LIZ;
    public final ConstraintLayout LIZIZ;
    public final FeedParam LIZJ;
    public FrameLayout LIZLLL;
    public ImageView LJ;
    public DuxRadiusImageView LJFF;
    public DuxRadiusImageView LJI;
    public IFeedViewHolder LJII;
    public View LJIIIIZZ;
    public Aweme LJIIIZ;
    public EntranceType LJIIJ;
    public final C1217680hgR LJIIJJI;
    public final C1217680hgR LJIIL;
    public final C1217680hgR LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public Integer LJIILLIIL;
    public boolean LJIIZILJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EntranceType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EntranceType[] $VALUES;
        public static final EntranceType NONE;
        public static final EntranceType PICTURE;
        public static final EntranceType SCAN;
        public static final EntranceType SHOOT;
        public final String iconType;

        public static EnumEntries<EntranceType> getEntries() {
            return $ENTRIES;
        }

        public final String getIconType() {
            return this.iconType;
        }

        public static EntranceType[] values() {
            return (EntranceType[]) $VALUES.clone();
        }

        static {
            EntranceType entranceType = new EntranceType("NONE", 0, "");
            NONE = entranceType;
            EntranceType entranceType2 = new EntranceType("SHOOT", 1, "shoot");
            SHOOT = entranceType2;
            EntranceType entranceType3 = new EntranceType("SCAN", 2, "scan");
            SCAN = entranceType3;
            EntranceType entranceType4 = new EntranceType("PICTURE", 3, "picture");
            PICTURE = entranceType4;
            EntranceType[] entranceTypeArr = {entranceType, entranceType2, entranceType3, entranceType4};
            $VALUES = entranceTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(entranceTypeArr);
        }

        public static EntranceType valueOf(String str) {
            return (EntranceType) Enum.valueOf(EntranceType.class, str);
        }

        public EntranceType(String str, int i, String str2) {
            this.iconType = str2;
        }
    }

    public final void LJ() throws Throwable {
        ImageView imageView;
        DuxRadiusImageView duxRadiusImageView;
        if (this.LIZLLL == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d0b38, this.LIZIZ, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
            layoutParams.endToStart = R.id.pqz;
            layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            this.LIZLLL = frameLayout;
            this.LIZIZ.addView(frameLayout);
            FrameLayout frameLayout2 = this.LIZLLL;
            DuxRadiusImageView duxRadiusImageView2 = null;
            if (frameLayout2 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id._4xa_res_0x7f0ac855);
            } else {
                imageView = null;
            }
            this.LJ = imageView;
            FrameLayout frameLayout3 = this.LIZLLL;
            if (frameLayout3 != null) {
                duxRadiusImageView = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id._4xe_res_0x7f0ac859);
            } else {
                duxRadiusImageView = null;
            }
            this.LJFF = duxRadiusImageView;
            FrameLayout frameLayout4 = this.LIZLLL;
            if (frameLayout4 != null) {
                duxRadiusImageView2 = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id._4xf_res_0x7f0ac85a);
            }
            this.LJI = duxRadiusImageView2;
            FrameLayout frameLayout5 = this.LIZLLL;
            if (frameLayout5 != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, frameLayout5, new ALambdaS910S0100000_26(this, 522));
            }
        }
        FrameLayout frameLayout6 = this.LIZLLL;
        if (frameLayout6 != null) {
            frameLayout6.setVisibility(0);
        }
    }

    public final void LJFF() {
        C1217680hgR c1217680hgR;
        int i;
        int iIntValue;
        Integer numLIZJ;
        Aweme aweme = this.LJIIIZ;
        if ((aweme == null || !aweme.isLive()) && this.LJIILL) {
            Keva keva = C1217760hgZ.LIZ;
            EntranceType entranceType = this.LJIIJ;
            int i2 = C1217700hgT.LIZ[entranceType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        c1217680hgR = null;
                    } else {
                        c1217680hgR = this.LJIILIIL;
                    }
                } else {
                    c1217680hgR = this.LJIIL;
                }
            } else {
                c1217680hgR = this.LJIIJJI;
            }
            int[] iArr = C1217710hgU.LIZ;
            int i3 = iArr[entranceType.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        i = UserPublishActiveness.INVALID_VALUE;
                    } else {
                        i = C1217760hgZ.LIZ.getInt("picture_guide_count", 0);
                    }
                } else {
                    i = C1217760hgZ.LIZ.getInt("scan_guide_count", 0);
                }
            } else {
                i = C1217760hgZ.LIZ.getInt("shoot_guide_count", 0);
            }
            if (c1217680hgR != null && (numLIZJ = c1217680hgR.LIZJ()) != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 0;
            }
            if (i < iIntValue) {
                int i4 = iArr[entranceType.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            C1217760hgZ.LIZ.storeInt("picture_guide_count", i + 1);
                        }
                    } else {
                        C1217760hgZ.LIZ.storeInt("scan_guide_count", i + 1);
                    }
                } else {
                    C1217760hgZ.LIZ.storeInt("shoot_guide_count", i + 1);
                }
                this.LJIILJJIL = 1;
                if (this.LJIIZILJ) {
                    FrameLayout frameLayout = this.LIZLLL;
                    if (frameLayout != null) {
                        TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0hga
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZLLL();
                            }
                        }, 500L);
                    }
                    this.LJIIZILJ = false;
                    return;
                }
                LIZLLL();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.VisualSearchBarBtn.LIZLLL():void");
    }

    public final boolean LIZ(C1217680hgR c1217680hgR) {
        Aweme aweme;
        VisualSearchStructV3 visualSearchStructV3;
        Aweme aweme2;
        VisualSearchStructV3 visualSearchStructV32;
        if ((c1217680hgR.LIZ() != 0 || (aweme2 = this.LJIIIZ) == null || (visualSearchStructV32 = aweme2.visualSearchInfo) == null || !visualSearchStructV32.isHighAccuracyEcom) && (c1217680hgR.LIZ() != 1 || (aweme = this.LJIIIZ) == null || (visualSearchStructV3 = aweme.visualSearchInfo) == null || !visualSearchStructV3.isHighRecallEcom)) {
            return false;
        }
        return true;
    }

    public final void LIZJ(String str) {
        String eventType;
        String eventType2;
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FeedParam feedParam = this.LIZJ;
        Integer numValueOf = null;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        FeedParam feedParam2 = this.LIZJ;
        if (feedParam2 != null) {
            eventType2 = feedParam2.getEventType();
        } else {
            eventType2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", eventType2);
        Aweme aweme = this.LJIIIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.LJIIIZ;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("is_fail_reason", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search_icon_fail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.VisualSearchBarBtn", "com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.VisualSearchBarBtn", "mobShowSearchIconFail", "(Ljava/lang/String;)V", "0");
    }

    public final void LIZIZ(String str, EntranceType entranceType) {
        String eventType;
        String eventType2;
        String aid;
        if (entranceType == EntranceType.NONE) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FeedParam feedParam = this.LIZJ;
        Integer numValueOf = null;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        FeedParam feedParam2 = this.LIZJ;
        if (feedParam2 != null) {
            eventType2 = feedParam2.getEventType();
        } else {
            eventType2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", eventType2);
        Aweme aweme = this.LJIIIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.LJIIIZ;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("icon_type", entranceType.getIconType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.VisualSearchBarBtn", "com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.VisualSearchBarBtn", "mobIconShowOrClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/search/entrance/mainstruct/detailpage/VisualSearchBarBtn$EntranceType;)V", "0");
    }

    public VisualSearchBarBtn(Activity activity, ConstraintLayout rootView, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = activity;
        this.LIZIZ = rootView;
        this.LIZJ = feedParam;
        this.LJIIJ = EntranceType.NONE;
        this.LJIIJJI = (C1217680hgR) VisualSearchDetailTopBarShootConfigExp.LIZIZ.getValue();
        this.LJIIL = VisualSearchDetailTopBarPictureConfigExp.LIZ();
        this.LJIILIIL = (C1217680hgR) VisualSearchDetailTopBarScanConfigExp.LIZIZ.getValue();
        this.LJIILL = true;
        this.LJIIZILJ = true;
    }
}
