package com.bytedance.android.shopping.anchorv3.auction;

import X.C20591615b5;
import X.C322560Cdv;
import X.C350590Di2;
import X.C350600Di3;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.PagedList;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.data.ActionObserver;
import com.bytedance.android.ec.core.data.LoadingStatus;
import com.bytedance.android.ec.core.data.PagingLoadingStatus;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.anchorv3.auction.AnchorV3AuctionOfferRecordsFragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes53.dex */
public final class AnchorV3AuctionOfferRecordsFragment extends BottomSheetDialogFragment implements QViewModelOwner, SceneInterface {
    public static final C322560Cdv Companion = new Object() { // from class: X.0Cdv
    };
    public OfferRecordsParams params;
    public final QUIManager uiManager = new QUIManager();
    public final Lazy viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C350590Di2.class), new ALambdaS838S0100000_7((Function0) new ALambdaS838S0100000_7((Fragment) this, 165), 166), new ALambdaS838S0100000_7(this, 167));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv3/auction/AnchorV3AuctionOfferRecordsFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnchorV3AuctionOfferRecordsFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    private final C350590Di2 getViewModel() {
        return (C350590Di2) this.viewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        OfferRecordsParams offerRecordsParams;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        OfferRecordsParams offerRecordsParams2 = null;
        if (arguments != null) {
            offerRecordsParams = (OfferRecordsParams) arguments.getParcelable("key_params");
        } else {
            offerRecordsParams = null;
        }
        if (offerRecordsParams instanceof OfferRecordsParams) {
            offerRecordsParams2 = offerRecordsParams;
        }
        this.params = offerRecordsParams2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C350600Di3<C20591615b5> c350600Di3 = null;
        this.uiManager.bind(AuctionOfferRecordsModule.class, null);
        QLiveData<Action<Unit>> qLiveData = getViewModel().f;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        qLiveData.observe(viewLifecycleOwner, new ActionObserver(new ALambdaS891S0100000_7(this, 70)));
        OfferRecordsParams offerRecordsParams = this.params;
        if (offerRecordsParams != null) {
            C350590Di2 viewModel = getViewModel();
            viewModel.getClass();
            C350600Di3<C20591615b5> c350600Di3LIZ = viewModel.a.LIZ(offerRecordsParams);
            viewModel.b = c350600Di3LIZ;
            LiveData<PagedList<C20591615b5>> liveData = c350600Di3LIZ.LIZ;
            Intrinsics.checkNotNullParameter(liveData, "<set-?>");
            viewModel.c = liveData;
            C350600Di3<C20591615b5> c350600Di32 = viewModel.b;
            if (c350600Di32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listing");
                c350600Di32 = null;
            }
            LiveData<PagingLoadingStatus> liveData2 = c350600Di32.LIZIZ;
            Intrinsics.checkNotNullParameter(liveData2, "<set-?>");
            viewModel.d = liveData2;
            C350600Di3<C20591615b5> c350600Di33 = viewModel.b;
            if (c350600Di33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listing");
            } else {
                c350600Di3 = c350600Di33;
            }
            LiveData<LoadingStatus> liveData3 = c350600Di3.LIZJ;
            Intrinsics.checkNotNullParameter(liveData3, "<set-?>");
            viewModel.e = liveData3;
        }
    }

    /* loaded from: classes33.dex */
    public static final class OfferRecordsParams implements Parcelable {
        public static final Parcelable.Creator<OfferRecordsParams> CREATOR = new Parcelable.Creator<OfferRecordsParams>() { // from class: X.0zye
            @Override // android.os.Parcelable.Creator
            public final AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams[] newArray(int i) {
                return new AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams[i];
            }

            @Override // android.os.Parcelable.Creator
            public final AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams(parcel.readString(), parcel.readInt());
            }
        };
        public final String a;
        public final int b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.a);
            dest.writeInt(this.b);
        }

        public OfferRecordsParams(String auctionId, int i) {
            Intrinsics.checkNotNullParameter(auctionId, "auctionId");
            this.a = auctionId;
            this.b = i;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.uiManager;
        AuctionOfferRecordsModule auctionOfferRecordsModule = new AuctionOfferRecordsModule();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(auctionOfferRecordsModule, PluginResourcesKt.pluginContext(contextRequireContext, true), this);
        return this.uiManager.rootView();
    }
}
