package com.ss.android.ugc.aweme.music.pagedata;

import X.AbstractC1336480km3;
import X.C1337580knp;
import X.C1337620knt;
import X.InterfaceC1332450kfY;
import X.InterfaceC1678950tgQ;
import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.music.pagedata.TrackParams;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrackParamsProxy implements InterfaceC1678950tgQ {
    public static final C1337580knp Companion = new InterfaceC1332450kfY<TrackParams>() { // from class: X.0knp
        @Override // X.InterfaceC1332450kfY
        public final TrackParams LIZ(Bundle bundle) {
            TrackParams trackParams = new TrackParams();
            trackParams.bindData(bundle);
            return trackParams;
        }
    };
    public static final String[] intentKeys = {"page_data_prefix_track_params", "page_data_prefix_extra_uri_data"};
    public final TrackParams origin;

    @Override // X.InterfaceC1678950tgQ
    public void clearSingleton() {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0knt] */
    @JvmStatic
    public static final C1337620knt builder() {
        Companion.getClass();
        return new AbstractC1336480km3() { // from class: X.0knt
            {
                new Bundle();
            }
        };
    }

    @Override // X.InterfaceC1678950tgQ
    public void update() {
        updateToBundle(this.origin.getOriginBundle());
    }

    public TrackParamsProxy(TrackParams origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }

    @JvmStatic
    public static TrackParams create(Bundle bundle) {
        Companion.getClass();
        TrackParams trackParams = new TrackParams();
        trackParams.bindData(bundle);
        return trackParams;
    }

    @Override // X.InterfaceC1678950tgQ
    public void updateToBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        TrackParams trackParams = this.origin;
        String trackParams2 = trackParams.getTrackParams();
        if (trackParams2 != null) {
            bundle.putString(intentKeys[0], trackParams2);
        }
        Uri extraUriData = trackParams.getExtraUriData();
        if (extraUriData != null) {
            String str = intentKeys[1];
            Intrinsics.checkNotNull(extraUriData, "null cannot be cast to non-null type android.os.Parcelable");
            bundle.putParcelable(str, extraUriData);
        }
    }

    @Override // X.InterfaceC1678950tgQ
    public void bindData(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        TrackParams trackParams = this.origin;
        trackParams.setOriginBundle(bundle);
        String[] strArr = intentKeys;
        if (bundle.containsKey(strArr[0]) && bundle.getString(strArr[0]) != null) {
            trackParams.setTrackParams(bundle.getString(strArr[0]));
        }
        if (bundle.containsKey(strArr[1]) && bundle.getParcelable(strArr[1]) != null) {
            trackParams.setExtraUriData((Uri) bundle.getParcelable(strArr[1]));
        }
    }

    @JvmStatic
    public static final void penetrateParams(Bundle bundle, Bundle newBundle) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(newBundle, "newBundle");
        if (bundle != null) {
            String[] strArr = intentKeys;
            if (bundle.containsKey(strArr[0])) {
                String str = strArr[0];
                newBundle.putString(str, bundle.getString(str));
            }
            if (bundle.containsKey(strArr[1])) {
                String str2 = strArr[1];
                newBundle.putParcelable(str2, bundle.getParcelable(str2));
            }
        }
    }
}
