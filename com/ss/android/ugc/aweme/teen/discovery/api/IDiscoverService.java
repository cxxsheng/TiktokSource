package com.ss.android.ugc.aweme.teen.discovery.api;

import X.InterfaceC1306350jzS;
import android.content.Context;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public interface IDiscoverService {
    Class<? extends Fragment> provideDiscoverFragmentClass();

    ITeenAlbumViewHolder provideTeenAlbumViewHolder(Context context, Function1<? super String, Boolean> function1, InterfaceC1306350jzS interfaceC1306350jzS, boolean z);

    void tryPreloadDiscoverData();
}
