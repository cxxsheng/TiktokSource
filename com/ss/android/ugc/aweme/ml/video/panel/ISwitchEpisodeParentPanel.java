package com.ss.android.ugc.aweme.ml.video.panel;

import X.C0XIC;
import X.C2384121IEl;
import X.C850500XHx;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.LanguageInfoStruct;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public class ISwitchEpisodeParentPanel extends Fragment implements QViewModelOwner {
    public long c;
    public boolean d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 515));
    public final ViewModelProvider.NewInstanceFactory f = new ViewModelProvider.NewInstanceFactory();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return this.f;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final C850500XHx getVm() {
        return (C850500XHx) this.e.getValue();
    }

    public final Map<String, String> uV() {
        EpisodePanelEnterParams episodePanelEnterParams;
        Bundle arguments = getArguments();
        if (arguments != null && (episodePanelEnterParams = (EpisodePanelEnterParams) arguments.getParcelable("enter_params")) != null) {
            return episodePanelEnterParams.f;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        EpisodePanelEnterParams episodePanelEnterParams;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (episodePanelEnterParams = (EpisodePanelEnterParams) arguments.getParcelable("enter_params")) != null && isAdded()) {
            getVm().a = episodePanelEnterParams.c;
        }
        EventBusWrapper.register(this);
    }

    public final void wV(EpisodePanelEnterParams enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        Bundle bundle = new Bundle();
        bundle.putParcelable("enter_params", enterParams);
        setArguments(bundle);
        if (isAdded()) {
            String str = getVm().a;
            getVm().a = enterParams.c;
            getVm().h.postValue(Boolean.valueOf(!Intrinsics.areEqual(str, enterParams.c)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLVPanelEpisodeSelectedChangeEvent(C0XIC event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme2 = event.LIZ;
        if (aweme2 != null && (aweme = event.LIZIZ) != null && Intrinsics.areEqual(getVm().a, aweme2.getAid()) && isAdded() && this.d) {
            String str = getVm().a;
            getVm().a = aweme.getAid();
            getVm().l.postValue(Boolean.valueOf(!Intrinsics.areEqual(str, aweme.getAid())));
        }
    }

    public final boolean vV(String str) {
        MetaInfo2 value;
        String str2;
        List<LanguageInfoStruct> list;
        if (!isAdded() || str == null || str.length() == 0 || (value = getVm().e.getValue()) == null) {
            return false;
        }
        HashSet hashSet = new HashSet();
        C2384121IEl albumInfo = value.getAlbumInfo();
        if (albumInfo != null) {
            str2 = albumInfo.LIZ;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        hashSet.add(str2);
        C2384121IEl albumInfo2 = value.getAlbumInfo();
        if (albumInfo2 != null && (list = albumInfo2.LJIILL) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str3 = ((LanguageInfoStruct) it.next()).albumId;
                if (str3 == null) {
                    str3 = "";
                }
                hashSet.add(str3);
            }
        }
        return !hashSet.contains(str);
    }
}
