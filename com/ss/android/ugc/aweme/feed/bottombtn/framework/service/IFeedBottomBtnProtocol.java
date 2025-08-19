package com.ss.android.ugc.aweme.feed.bottombtn.framework.service;

/* loaded from: classes12.dex */
public interface IFeedBottomBtnProtocol extends IFeedInteractionProtocol {

    public static final class DefaultImpls {
        public static String getGroup(IFeedBottomBtnProtocol iFeedBottomBtnProtocol) {
            return null;
        }
    }

    String getGroup();

    String getName();
}
