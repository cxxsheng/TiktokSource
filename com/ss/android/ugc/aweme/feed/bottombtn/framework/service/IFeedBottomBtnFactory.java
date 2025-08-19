package com.ss.android.ugc.aweme.feed.bottombtn.framework.service;

import X.C18EE;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;

/* loaded from: classes40.dex */
public interface IFeedBottomBtnFactory {
    public static final C18EE LIZ = C18EE.LIZ;

    IFeedBottomBtnBizModule createModule();

    List<String> createQIMustId();

    IFeedBottomBtnProtocol getProtocol();

    boolean shouldCreateModule(FeedParam feedParam);
}
