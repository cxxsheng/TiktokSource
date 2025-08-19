package com.ss.android.ugc.aweme.services.publish;

/* loaded from: classes38.dex */
public interface IPublishAnchorExtensionMobService {
    boolean getHasUserOperate();

    void mobAddAnchorContent(ExtensionMisc extensionMisc, Integer num, String str);

    void mobClickAggregateAnchorEntrance(ExtensionMisc extensionMisc);

    void mobClickSingleAnchorEntrance(ExtensionMisc extensionMisc, Integer num, String str);

    void mobQuitAnchorList(ExtensionMisc extensionMisc);

    void mobRemoveAnchorContent(ExtensionMisc extensionMisc, Integer num, String str);

    void mobShowAggregateAnchorEntrance(ExtensionMisc extensionMisc);

    void mobShowSingleAnchorEntrance(ExtensionMisc extensionMisc, Integer num, String str, String str2);

    void setHasUserOperate(boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ void mobShowSingleAnchorEntrance$default(IPublishAnchorExtensionMobService iPublishAnchorExtensionMobService, ExtensionMisc extensionMisc, Integer num, String str, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    str2 = null;
                }
                iPublishAnchorExtensionMobService.mobShowSingleAnchorEntrance(extensionMisc, num, str, str2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mobShowSingleAnchorEntrance");
        }
    }
}
