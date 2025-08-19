package com.ss.android.ugc.aweme.feed.model;

import X.C01Z8;
import X.C2253641D2p;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RelationLabelHelper {
    public static final RelationLabelHelper INSTANCE = new RelationLabelHelper();

    public static final class LabelType {
        public static final LabelType INSTANCE = new LabelType();
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme) {
        if (aweme.feedRelationLabel != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(RelationDynamicLabel relationDynamicLabel) {
        if (relationDynamicLabel == null || relationDynamicLabel.type != 100) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJFF(RelationDynamicLabel relationDynamicLabel) {
        if (relationDynamicLabel == null || relationDynamicLabel.type != 27) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJI(RelationDynamicLabel relationDynamicLabel) {
        if (relationDynamicLabel == null || relationDynamicLabel.type != 26) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(RelationDynamicLabel relationLabel) {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(relationLabel, "relationLabel");
        if (relationLabel.showType == 2) {
            UrlModel urlModel = relationLabel.labelInfoBackgroundImage;
            if (urlModel != null) {
                urlList = urlModel.getUrlList();
            } else {
                urlList = null;
            }
            if (!CollectionUtils.isEmpty(urlList)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(Aweme aweme) {
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        if (!c2253641D2p.LJJJJJ(aweme) && !c2253641D2p.LJIJJLI(aweme, null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        List<AwemeLabelModel> videoLabels;
        try {
            Integer showFromDuoshanLabel = C01Z8.LIZIZ.LIZ.getShowFromDuoshanLabel();
            if (showFromDuoshanLabel != null) {
                if (showFromDuoshanLabel.intValue() == 1 && aweme != null && (videoLabels = aweme.getVideoLabels()) != null) {
                    if ((videoLabels instanceof Collection) && videoLabels.isEmpty()) {
                        return false;
                    }
                    for (AwemeLabelModel awemeLabelModel : videoLabels) {
                        if (awemeLabelModel != null && awemeLabelModel.labelType == 100) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.rel39", "haduosha12lab", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return false;
    }
}
