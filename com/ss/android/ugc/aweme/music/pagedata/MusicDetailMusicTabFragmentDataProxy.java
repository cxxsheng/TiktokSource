package com.ss.android.ugc.aweme.music.pagedata;

import X.AbstractC1336480km3;
import X.C1679010tgW;
import X.C1679020tgX;
import X.C1679030tgY;
import X.InterfaceC1332450kfY;
import X.InterfaceC1678950tgQ;
import android.os.Bundle;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailMusicTabFragmentData;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MusicDetailMusicTabFragmentDataProxy implements InterfaceC1678950tgQ {
    public static final C1679010tgW Companion = new InterfaceC1332450kfY<MusicDetailMusicTabFragmentData>() { // from class: X.0tgW
        @Override // X.InterfaceC1332450kfY
        public final MusicDetailMusicTabFragmentData LIZ(Bundle bundle) {
            MusicDetailMusicTabFragmentData musicDetailMusicTabFragmentData = new MusicDetailMusicTabFragmentData();
            musicDetailMusicTabFragmentData.bindData(bundle);
            return musicDetailMusicTabFragmentData;
        }
    };
    public static final String[] intentKeys = {"detail_from", "aweme_id", "page_data_prefix_event_label", "process_id", "id"};
    public final MusicDetailMusicTabFragmentData origin;

    @Override // X.InterfaceC1678950tgQ
    public void clearSingleton() {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tgY] */
    @JvmStatic
    public static final C1679030tgY penetrateBuilder() {
        Companion.getClass();
        return new AbstractC1336480km3() { // from class: X.0tgY
        };
    }

    @Override // X.InterfaceC1678950tgQ
    public void update() {
        updateToBundle(this.origin.getOriginBundle());
    }

    public MusicDetailMusicTabFragmentDataProxy(MusicDetailMusicTabFragmentData origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tgX] */
    @JvmStatic
    public static final C1679020tgX builder(final String fromWhereDoc) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(fromWhereDoc, "fromWhereDoc");
        return new AbstractC1336480km3(fromWhereDoc) { // from class: X.0tgX
            {
                Bundle bundle = new Bundle();
                Intrinsics.checkNotNullParameter(fromWhereDoc, "fromWhereDoc");
                super(bundle, fromWhereDoc);
            }
        };
    }

    @JvmStatic
    public static MusicDetailMusicTabFragmentData create(Bundle bundle) {
        Companion.getClass();
        MusicDetailMusicTabFragmentData musicDetailMusicTabFragmentData = new MusicDetailMusicTabFragmentData();
        musicDetailMusicTabFragmentData.bindData(bundle);
        return musicDetailMusicTabFragmentData;
    }

    @Override // X.InterfaceC1678950tgQ
    public void updateToBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        MusicDetailMusicTabFragmentData musicDetailMusicTabFragmentData = this.origin;
        String detailFrom = musicDetailMusicTabFragmentData.getDetailFrom();
        if (detailFrom != null) {
            bundle.putString(intentKeys[0], detailFrom);
        }
        String awemeId = musicDetailMusicTabFragmentData.getAwemeId();
        if (awemeId != null) {
            bundle.putString(intentKeys[1], awemeId);
        }
        String[] strArr = intentKeys;
        bundle.putString(strArr[2], musicDetailMusicTabFragmentData.getEventLabel());
        bundle.putString(strArr[3], musicDetailMusicTabFragmentData.getProcessId());
        String musicId = musicDetailMusicTabFragmentData.getMusicId();
        if (musicId != null) {
            bundle.putString(strArr[4], musicId);
        }
    }

    @Override // X.InterfaceC1678950tgQ
    public void bindData(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        MusicDetailMusicTabFragmentData musicDetailMusicTabFragmentData = this.origin;
        musicDetailMusicTabFragmentData.setOriginBundle(bundle);
        String[] strArr = intentKeys;
        if (bundle.containsKey(strArr[0]) && bundle.getString(strArr[0]) != null) {
            musicDetailMusicTabFragmentData.setDetailFrom(bundle.getString(strArr[0]));
        }
        if (bundle.containsKey(strArr[1]) && bundle.getString(strArr[1]) != null) {
            musicDetailMusicTabFragmentData.setAwemeId(bundle.getString(strArr[1]));
        }
        if (bundle.containsKey(strArr[2]) && bundle.getString(strArr[2]) != null) {
            String string = bundle.getString(strArr[2]);
            Intrinsics.checkNotNull(string);
            musicDetailMusicTabFragmentData.setEventLabel(string);
        }
        if (bundle.containsKey(strArr[3]) && bundle.getString(strArr[3]) != null) {
            String string2 = bundle.getString(strArr[3]);
            Intrinsics.checkNotNull(string2);
            musicDetailMusicTabFragmentData.setProcessId(string2);
        }
        if (bundle.containsKey(strArr[4]) && bundle.getString(strArr[4]) != null) {
            musicDetailMusicTabFragmentData.setMusicId(bundle.getString(strArr[4]));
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
                newBundle.putString(str2, bundle.getString(str2));
            }
            if (bundle.containsKey(strArr[3])) {
                String str3 = strArr[3];
                newBundle.putString(str3, bundle.getString(str3));
            }
            if (bundle.containsKey(strArr[4])) {
                String str4 = strArr[4];
                newBundle.putString(str4, bundle.getString(str4));
            }
        }
    }
}
