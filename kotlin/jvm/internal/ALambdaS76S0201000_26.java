package kotlin.jvm.internal;

import X.C1226430huY;
import X.C1226450hua;
import X.InterfaceC1220280hkd;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.discover.commodity.view.adapter.ExtendAlbumAdapter;
import com.ss.android.ugc.aweme.discover.commodity.view.adapter.ExtendAlbumV2Adapter;
import com.ss.android.ugc.aweme.hotspot.hotsearch.model.HotSearchStruct;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module.SearchAiEntityDataHandlerModule;
import com.ss.android.ugc.aweme.search.model.HotSearchAwemeListModel;
import com.ss.android.ugc.aweme.search.model.HotSearchDataSource;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ALambdaS76S0201000_26 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S0201000_26 aLambdaS76S0201000_26, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1220280hkd interfaceC1220280hkd = ((ExtendAlbumAdapter) aLambdaS76S0201000_26.l1).d;
        if (interfaceC1220280hkd != null) {
            interfaceC1220280hkd.LIZ(aLambdaS76S0201000_26.i2, (MediaModel) aLambdaS76S0201000_26.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S0201000_26 aLambdaS76S0201000_26, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1220280hkd interfaceC1220280hkd = ((ExtendAlbumV2Adapter) aLambdaS76S0201000_26.l1).c;
        if (interfaceC1220280hkd != null) {
            interfaceC1220280hkd.LIZ(aLambdaS76S0201000_26.i2, (MediaModel) aLambdaS76S0201000_26.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS76S0201000_26 aLambdaS76S0201000_26, Object obj) {
        ((HotSearchAwemeListModel) aLambdaS76S0201000_26.l0).setData(((HotSearchDataSource) aLambdaS76S0201000_26.l1).getKey(), ((HotSearchStruct) obj).getAwemeList());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS76S0201000_26 aLambdaS76S0201000_26, Object obj) {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new C1226450hua((C1226430huY) aLambdaS76S0201000_26.l1, (Fragment) aLambdaS76S0201000_26.l0, aLambdaS76S0201000_26.i2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS76S0201000_26 aLambdaS76S0201000_26, Object obj) {
        int size;
        FeedStructModel feedStructModel = (FeedStructModel) obj;
        SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule = (SearchAiEntityDataHandlerModule) aLambdaS76S0201000_26.l1;
        Intrinsics.checkNotNull(feedStructModel);
        int iL0 = SearchAiEntityDataHandlerModule.L0(searchAiEntityDataHandlerModule, feedStructModel);
        boolean z = false;
        if (iL0 == aLambdaS76S0201000_26.i2) {
            Ref.IntRef intRef = (Ref.IntRef) aLambdaS76S0201000_26.l0;
            int i = intRef.element;
            CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
            if (children != null) {
                size = children.size();
            } else {
                size = 0;
            }
            intRef.element = i + size;
        }
        if (iL0 != aLambdaS76S0201000_26.i2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0201000_26(int i, HotSearchAwemeListModel hotSearchAwemeListModel, HotSearchDataSource hotSearchDataSource, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = hotSearchAwemeListModel;
        this.l1 = hotSearchDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0201000_26(SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule, int i, Ref.IntRef intRef, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = searchAiEntityDataHandlerModule;
        this.i2 = i;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0201000_26(ExtendAlbumV2Adapter extendAlbumV2Adapter, int i, MediaModel mediaModel, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = extendAlbumV2Adapter;
        this.i2 = i;
        this.l0 = mediaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0201000_26(ExtendAlbumAdapter extendAlbumAdapter, int i, MediaModel mediaModel, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = extendAlbumAdapter;
        this.i2 = i;
        this.l0 = mediaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0201000_26(C1226430huY c1226430huY, Fragment fragment, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1226430huY;
        this.l0 = fragment;
        this.i2 = i;
    }
}
