package com.ss.android.ugc.aweme.hotsoon.ad.api.service;

import X.AbstractC1018040cUR;
import X.InterfaceC1477705jg;
import X.InterfaceC891470YrO;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes15.dex */
public interface IHotsoonAdService {
    void c2FeedAdDislike(Aweme aweme);

    InterfaceC891470YrO createDelegate(View view, RecyclerView recyclerView);

    List<AbstractC1018040cUR<List<Aweme>>> generate(Fragment fragment, InterfaceC1477705jg interfaceC1477705jg);
}
