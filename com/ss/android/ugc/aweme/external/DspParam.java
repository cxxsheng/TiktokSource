package com.ss.android.ugc.aweme.external;

import X.C2191541Aj7;
import X.C2193291Alw;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.external.DspParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspParam implements Parcelable {
    public static final C2191541Aj7 CREATOR = new Parcelable.Creator<DspParam>() { // from class: X.1Aj7
        @Override // android.os.Parcelable.Creator
        public final DspParam[] newArray(int i) {
            return new DspParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DspParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DspParam(parcel);
        }
    };
    public AggregatedParams aggregatedParams;
    public DiversionEntranceParam diversionEntranceParam;
    public MiniLunaInteractParams interactParams;
    public RequestParam lunaDetailRequestParam;
    public MobParam mobParam;
    public PageParam pageParam;
    public PlayerParam playerParam;
    public RequestParam requestParam;
    public Bundle sceneRelatedExtra;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DspParam() {
    }

    public final AggregatedParams getAggregatedParams() {
        return this.aggregatedParams;
    }

    public final DiversionEntranceParam getDiversionEntranceParam() {
        return this.diversionEntranceParam;
    }

    public final MiniLunaInteractParams getInteractParams() {
        return this.interactParams;
    }

    public final RequestParam getLunaDetailRequestParam() {
        return this.lunaDetailRequestParam;
    }

    public final MobParam getMobParam() {
        return this.mobParam;
    }

    public final PageParam getPageParam() {
        return this.pageParam;
    }

    public final PlayerParam getPlayerParam() {
        return this.playerParam;
    }

    public final RequestParam getRequestParam() {
        return this.requestParam;
    }

    public final Bundle getSceneRelatedExtra() {
        return this.sceneRelatedExtra;
    }

    public final void setAggregatedParams(AggregatedParams aggregatedParams) {
        this.aggregatedParams = aggregatedParams;
    }

    public final void setDiversionEntranceParam(DiversionEntranceParam diversionEntranceParam) {
        this.diversionEntranceParam = diversionEntranceParam;
    }

    public final void setInteractParams(MiniLunaInteractParams miniLunaInteractParams) {
        this.interactParams = miniLunaInteractParams;
    }

    public final void setLunaDetailRequestParam(RequestParam requestParam) {
        this.lunaDetailRequestParam = requestParam;
    }

    public final void setMobParam(MobParam mobParam) {
        this.mobParam = mobParam;
    }

    public final void setPageParam(PageParam pageParam) {
        this.pageParam = pageParam;
    }

    public final void setPlayerParam(PlayerParam playerParam) {
        this.playerParam = playerParam;
    }

    public final void setRequestParam(RequestParam requestParam) {
        this.requestParam = requestParam;
    }

    public final void setSceneRelatedExtra(Bundle bundle) {
        this.sceneRelatedExtra = bundle;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DspParam(C2193291Alw builder) {
        this();
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.mobParam = builder.LIZ;
        this.requestParam = builder.LIZLLL;
        this.pageParam = builder.LIZIZ;
        this.diversionEntranceParam = builder.LIZJ;
        this.sceneRelatedExtra = null;
        this.playerParam = builder.LJ;
        this.aggregatedParams = builder.LJFF;
        this.interactParams = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DspParam(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.mobParam = (MobParam) parcel.readParcelable(MobParam.class.getClassLoader());
        this.requestParam = (RequestParam) parcel.readParcelable(RequestParam.class.getClassLoader());
        this.pageParam = (PageParam) parcel.readParcelable(PageParam.class.getClassLoader());
        this.diversionEntranceParam = (DiversionEntranceParam) parcel.readParcelable(DiversionEntranceParam.class.getClassLoader());
        this.sceneRelatedExtra = parcel.readBundle(Bundle.class.getClassLoader());
        this.lunaDetailRequestParam = (RequestParam) parcel.readParcelable(RequestParam.class.getClassLoader());
        this.playerParam = (PlayerParam) parcel.readParcelable(PlayerParam.class.getClassLoader());
        this.aggregatedParams = (AggregatedParams) parcel.readParcelable(AggregatedParams.class.getClassLoader());
        this.interactParams = (MiniLunaInteractParams) parcel.readParcelable(MiniLunaInteractParams.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.mobParam, i);
        parcel.writeParcelable(this.requestParam, i);
        parcel.writeParcelable(this.pageParam, i);
        parcel.writeParcelable(this.diversionEntranceParam, i);
        parcel.writeBundle(this.sceneRelatedExtra);
        parcel.writeParcelable(this.lunaDetailRequestParam, i);
        parcel.writeParcelable(this.playerParam, i);
        parcel.writeParcelable(this.aggregatedParams, i);
        parcel.writeParcelable(this.interactParams, i);
    }
}
