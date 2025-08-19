package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model;

import X.C0Y11;
import X.InterfaceC862100Xl7;
import X.InterfaceC863250Xmy;
import X.InterfaceC865710Xqw;
import X.InterfaceC867350Xta;
import X.InterfaceC868510XvS;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import X.InterfaceC886170Yiq;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCardStaggerModel extends SearchCardParams {
    public InterfaceC868510XvS C1;
    public InterfaceC872300Y3t H0;
    public String H1;
    public C0Y11 L0;
    public Function0<String> L1;
    public SearchRecomWordModel P0;
    public String P1;
    public boolean V0;
    public final Fragment W;

    /* renamed from: X, reason: collision with root package name */
    public SearchResultParam f9458X;

    /* renamed from: Y, reason: collision with root package name */
    public Function0<Integer> f9459Y;
    public ItemMobParam Z;
    public InterfaceC872790Y5q b1;
    public AnchorType g1;
    public InterfaceC865710Xqw p1;
    public InterfaceC863250Xmy u1;
    public InterfaceC886170Yiq v1;
    public InterfaceC867350Xta x1;
    public Object y1;

    @Override // com.ss.android.ugc.aweme.base.SearchCardParams
    public final ItemMobParam LIZJ() {
        return this.Z;
    }

    @Override // com.ss.android.ugc.aweme.base.SearchCardParams
    public final C0Y11 LIZLLL() {
        return this.L0;
    }

    @Override // com.ss.android.ugc.aweme.base.SearchCardParams
    public final SearchResultParam LJ() {
        return this.f9458X;
    }

    @Override // com.ss.android.ugc.aweme.base.SearchCardParams
    public final String getEventType() {
        return this.H1;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class AnchorType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnchorType[] $VALUES;
        public static final AnchorType ANCHOR_LYNX;
        public static final AnchorType ANCHOR_NATIVE;
        public static final AnchorType ANCHOR_NONE;

        public static EnumEntries<AnchorType> getEntries() {
            return $ENTRIES;
        }

        public static AnchorType[] values() {
            return (AnchorType[]) $VALUES.clone();
        }

        static {
            AnchorType anchorType = new AnchorType("ANCHOR_NONE", 0);
            ANCHOR_NONE = anchorType;
            AnchorType anchorType2 = new AnchorType("ANCHOR_NATIVE", 1);
            ANCHOR_NATIVE = anchorType2;
            AnchorType anchorType3 = new AnchorType("ANCHOR_LYNX", 2);
            ANCHOR_LYNX = anchorType3;
            AnchorType[] anchorTypeArr = {anchorType, anchorType2, anchorType3};
            $VALUES = anchorTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(anchorTypeArr);
        }

        public static AnchorType valueOf(String str) {
            return (AnchorType) Enum.valueOf(AnchorType.class, str);
        }

        public AnchorType(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.base.SearchCardParams
    public final void LJII(ItemMobParam itemMobParam) {
        this.Z = itemMobParam;
    }

    public /* synthetic */ SearchCardStaggerModel(Fragment fragment) {
        this(fragment, new InterfaceC862100Xl7() { // from class: X.0Xtg
            @Override // X.InterfaceC862100Xl7
            public final AbstractC1023460cdB<?, ?> LJIIZILJ() {
                return null;
            }

            @Override // X.InterfaceC862100Xl7
            public final InterfaceC872300Y3t LJIJI() {
                return null;
            }

            @Override // X.InterfaceC862100Xl7
            public final InterfaceC871420Y0j LJIJJ() {
                return null;
            }

            @Override // X.InterfaceC862100Xl7
            public final MixItemInteractListener LJIJJLI() {
                return null;
            }

            @Override // X.InterfaceC862100Xl7
            public final C0ZHL LJIL() {
                return null;
            }

            @Override // X.InterfaceC862100Xl7
            public final int getDisplayPosition() {
                return 0;
            }

            @Override // X.InterfaceC862100Xl7
            public final a0 getScrollStateManager() {
                return null;
            }

            @Override // X.InterfaceC862100Xl7
            public final C874120YAt LIZ() {
                return new C874120YAt();
            }

            @Override // X.InterfaceC862100Xl7
            public final Fragment fragment() {
                return new Fragment();
            }

            @Override // X.InterfaceC862100Xl7
            public final C1074360dxH LJIJ() {
                return new C1074360dxH("", 0);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCardStaggerModel(Fragment fragment, InterfaceC862100Xl7 context) {
        super(context);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        this.W = fragment;
        this.f9459Y = AFLambdaS319S0000000_21.get$arr$(276);
        this.g1 = AnchorType.ANCHOR_NONE;
    }
}
