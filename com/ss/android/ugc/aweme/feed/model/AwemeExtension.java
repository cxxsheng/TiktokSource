package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.ugc.aweme.AwemeAigcStruct;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class AwemeExtension {
    public static final String filterCreateGroupShare = "is_filter_create_group_share";
    public static final String imEntrance = "entrance";
    public static final String imFromLongPress = "im_from_long_press";
    public static final String supportCreateGroupShare = "is_support_create_group_share";
    public static final String supportEdit = "is_support_im_edit";
    public static final String supportIndexToPosition = "is_support_im_index_to_position";

    public static final void LJIIIZ(Aweme aweme) {
        aweme.putOtherParams(filterCreateGroupShare, Boolean.TRUE);
    }

    public static final String LIZ(Aweme aweme) {
        String str = (String) aweme.getOtherParam(imEntrance);
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final void LJIIL(Aweme aweme) {
        if (aweme != null) {
            aweme.putOtherParams(supportCreateGroupShare, Boolean.TRUE);
        }
    }

    public static final void LJIILIIL(Aweme aweme) {
        if (aweme != null) {
            aweme.putOtherParams(supportEdit, Boolean.TRUE);
        }
    }

    public static final void LJIILJJIL(Aweme aweme) {
        if (aweme != null) {
            aweme.putOtherParams(supportIndexToPosition, Boolean.TRUE);
        }
    }

    public static final boolean LIZJ(Aweme aweme) {
        AnchorInfo anchorInfo;
        Integer num;
        if (aweme == null || (anchorInfo = aweme.anchorInfo) == null || (num = anchorInfo.type) == null || num.intValue() != 11003) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(Aweme aweme) {
        Boolean bool = (Boolean) aweme.getOtherParam(filterCreateGroupShare);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJ(Aweme aweme) {
        Boolean bool;
        if (aweme != null && (bool = (Boolean) aweme.getOtherParam(imFromLongPress)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJFF(Aweme aweme) {
        AnchorInfo anchorInfo;
        Integer num;
        if (aweme == null || (anchorInfo = aweme.anchorInfo) == null || (num = anchorInfo.type) == null || num.intValue() != 1002) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(Aweme aweme) {
        Boolean bool;
        if (aweme != null && (bool = (Boolean) aweme.getOtherParam(supportCreateGroupShare)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJII(Aweme aweme) {
        Boolean bool;
        if (aweme != null && (bool = (Boolean) aweme.getOtherParam(supportEdit)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJIIIIZZ(Aweme aweme) {
        Boolean bool;
        if (aweme != null && (bool = (Boolean) aweme.getOtherParam(supportIndexToPosition)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        Object objCreateFailure;
        if (aweme != null) {
            AwemeAigcStruct awemeAigcStruct = aweme.aigcInfo;
            if (awemeAigcStruct != null && awemeAigcStruct.isStickerAigc == 1) {
                return true;
            }
            NewFaceStickerBean stickerEntranceInfo = aweme.getStickerEntranceInfo();
            if (stickerEntranceInfo != null) {
                String str = stickerEntranceInfo.extra;
                Object obj = null;
                if (str != null) {
                    try {
                        objCreateFailure = new JSONObject(str);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.awe125", "isexhaboofie", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    if (jSONObject != null && jSONObject.optBoolean("isAI", false)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final void LJIIJJI(Aweme aweme, String str) {
        if (aweme != null) {
            aweme.putOtherParams(imEntrance, str);
        }
    }

    public static final void LJIIJ(Aweme aweme, boolean z) {
        if (aweme != null) {
            aweme.putOtherParams(imFromLongPress, Boolean.valueOf(z));
        }
    }
}
