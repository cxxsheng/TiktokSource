package com.ss.android.ugc.aweme.listen.v2.datasource;

import X.AbstractC20195513tO;
import X.C1231120i27;
import X.C20140813kZ;
import X.C20204713us;
import X.C554370Lhw;
import X.InterfaceC1351250l9s;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ListenAwemeDetailFlow extends AbstractC20195513tO implements ByteXGenericLifecycleObserver {
    public final Lazy A;
    public final Lazy B;
    public final List<C20140813kZ> C;
    public final Fragment x;
    public final InterfaceC1351250l9s y;
    public final C20204713us z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onFragmentDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onFragmentDestroy() {
        this.y.unInit();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes6.dex */
    public static final class RequestType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestType[] $VALUES;
        public static final RequestType LOAD_MORE;
        public static final RequestType LOAD_PRE;
        public static final RequestType NONE;
        public static final RequestType REFRESH;

        public static EnumEntries<RequestType> getEntries() {
            return $ENTRIES;
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }

        static {
            RequestType requestType = new RequestType("NONE", 0);
            NONE = requestType;
            RequestType requestType2 = new RequestType("REFRESH", 1);
            REFRESH = requestType2;
            RequestType requestType3 = new RequestType("LOAD_MORE", 2);
            LOAD_MORE = requestType3;
            RequestType requestType4 = new RequestType("LOAD_PRE", 3);
            LOAD_PRE = requestType4;
            RequestType[] requestTypeArr = {requestType, requestType2, requestType3, requestType4};
            $VALUES = requestTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestTypeArr);
        }

        public static RequestType valueOf(String str) {
            return (RequestType) Enum.valueOf(RequestType.class, str);
        }

        public RequestType(String str, int i) {
        }
    }

    public final C1231120i27 Il1() {
        return (C1231120i27) this.B.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw<C20140813kZ> ql1() {
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(54);
        return new C554370Lhw<C20140813kZ>(aFLambdaS384S0000000_26) { // from class: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeDetailFlow$initDataSet$1
            @Override // X.C554370Lhw
            public final void LIZ(C20140813kZ c20140813kZ) {
                C20140813kZ item = c20140813kZ;
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZLLL.Hl1(item);
            }

            @Override // X.C554370Lhw
            public final void LIZLLL(List<C20140813kZ> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) AFLambdaS384S0000000_26.get$arr$(53));
            }
        };
    }

    public final FeedParam LJJIL() {
        FeedParam feedParam;
        ListenAwemeFragmentVM listenAwemeFragmentVM = (ListenAwemeFragmentVM) this.A.getValue();
        if (listenAwemeFragmentVM == null || (feedParam = listenAwemeFragmentVM.d) == null) {
            return new FeedParam();
        }
        return feedParam;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        String string;
        String string2;
        RequestType requestType = RequestType.NONE;
        C1231120i27 c1231120i27Il1 = Il1();
        String string3 = null;
        if (map != null) {
            string = FormatExtensionKtKt.getString(map, "enter_from");
            string2 = FormatExtensionKtKt.getString(map, "previous_page");
            string3 = FormatExtensionKtKt.getString(map, "is_preload");
        } else {
            string = null;
            string2 = null;
        }
        c1231120i27Il1.LIZIZ("load_more", string, string2, string3);
        this.y.request(4, LJJIL(), LJJIL().getVideoType(), false);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
        String string;
        String string2;
        RequestType requestType = RequestType.NONE;
        C1231120i27 c1231120i27Il1 = Il1();
        String string3 = null;
        if (map != null) {
            string = FormatExtensionKtKt.getString(map, "enter_from");
            string2 = FormatExtensionKtKt.getString(map, "previous_page");
            string3 = FormatExtensionKtKt.getString(map, "is_preload");
        } else {
            string = null;
            string2 = null;
        }
        c1231120i27Il1.LIZIZ("load_up", string, string2, string3);
        this.y.request(2, LJJIL(), LJJIL().getVideoType(), false);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        String string;
        String string2;
        RequestType requestType = RequestType.NONE;
        C1231120i27 c1231120i27Il1 = Il1();
        String string3 = null;
        if (map != null) {
            string = FormatExtensionKtKt.getString(map, "enter_from");
            string2 = FormatExtensionKtKt.getString(map, "previous_page");
            string3 = FormatExtensionKtKt.getString(map, "is_preload");
        } else {
            string = null;
            string2 = null;
        }
        c1231120i27Il1.LIZIZ("refresh", string, string2, string3);
        this.y.request(1, LJJIL(), LJJIL().getVideoType(), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.13us] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ListenAwemeDetailFlow(androidx.fragment.app.Fragment r10, X.InterfaceC1351250l9s r11) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeDetailFlow.<init>(androidx.fragment.app.Fragment, X.0l9s):void");
    }
}
