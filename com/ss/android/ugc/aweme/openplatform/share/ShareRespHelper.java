package com.ss.android.ugc.aweme.openplatform.share;

import X.C0LGG;
import X.C0LHO;
import X.C0LI7;
import X.C0LIT;
import X.C535900KtF;
import X.C544440LGt;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.model.DYBaseRequest;
import com.ss.android.ugc.aweme.openplatform.model.DYBaseResp;
import com.ss.android.ugc.aweme.openplatform.model.Share$Request;
import com.ss.android.ugc.aweme.openplatform.model.Share$Response;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class ShareRespHelper {
    public final Activity LIZ;

    public static final class ThirdShareError {
        public final int LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 253));
        public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 254));

        public final int LIZ() {
            return ((Number) this.LJ.getValue()).intValue();
        }

        public final String LIZIZ() {
            String str;
            StringBuilder sb = new StringBuilder();
            List<String> list = Utils.LIZ;
            int iLIZ = LIZ();
            if (iLIZ != 20000) {
                if (iLIZ != 20021) {
                    if (iLIZ != 22001) {
                        if (iLIZ != 20037) {
                            if (iLIZ != 20038) {
                                if (iLIZ != 20040) {
                                    if (iLIZ != 20041) {
                                        switch (iLIZ) {
                                            case 20002:
                                                str = "Params parsing error, media resource type difference you pass";
                                                break;
                                            case 20003:
                                                str = "Not enough permissions to operation.";
                                                break;
                                            case 20004:
                                                str = "User not login";
                                                break;
                                            case 20005:
                                                str = "No album permissions";
                                                break;
                                            case 20006:
                                                str = "Network error";
                                                break;
                                            case 20007:
                                                str = "Video doesn't meet requirements";
                                                break;
                                            case 20008:
                                                str = "Photo doesn't meet requirements";
                                                break;
                                            case 20009:
                                                str = "Timestamp check failed";
                                                break;
                                            case 20010:
                                                str = "Processing photo resources faild";
                                                break;
                                            case 20011:
                                                str = "Video resolution doesn't meet requirements";
                                                break;
                                            case 20012:
                                                str = "Video format is not supported";
                                                break;
                                            case 20013:
                                                str = "Sharing canceled";
                                                break;
                                            case 20014:
                                                str = "Another video is currently uploading";
                                                break;
                                            case 20015:
                                                str = "Users store shared content for draft or user accounts are not allowed to post videos";
                                                break;
                                            case 20016:
                                                str = "Post com.ss.android.ugc.aweme.openplatform.share.share content failed";
                                                break;
                                            case 20017:
                                                str = "Invalid url";
                                                break;
                                            case 20018:
                                                str = "invalid user";
                                                break;
                                            case 20019:
                                                str = "Is watching live";
                                                break;
                                            default:
                                                switch (iLIZ) {
                                                    case 20024:
                                                        str = "sd card not available";
                                                        break;
                                                    case 20025:
                                                        str = "capability unavailable";
                                                        break;
                                                    case 20026:
                                                        str = "download file fail";
                                                        break;
                                                    case 20027:
                                                        str = "verify signature fail";
                                                        break;
                                                    case 20028:
                                                        str = "The group must be created by a whitelisted user";
                                                        break;
                                                    case 20029:
                                                        str = "guest mode";
                                                        break;
                                                    default:
                                                        switch (iLIZ) {
                                                            case 20033:
                                                                str = "The group type invalid";
                                                                break;
                                                            case 20034:
                                                                str = "cancel";
                                                                break;
                                                            case 20035:
                                                                str = "video is not public";
                                                                break;
                                                            default:
                                                                str = "Unknown";
                                                                break;
                                                        }
                                                }
                                        }
                                    } else {
                                        str = "package not match.";
                                    }
                                } else {
                                    str = "star enter fail";
                                }
                            } else {
                                str = "music doesn't meet requirements";
                            }
                        } else {
                            str = "tools inner failure";
                        }
                    } else {
                        str = "Unsupported resolution";
                    }
                } else {
                    str = "Download plugin failed";
                }
            } else {
                str = "Success";
            }
            sb.append(str);
            sb.append(";");
            if (LIZ() != this.LIZ) {
                sb.append(" origin_error_code=");
                sb.append(this.LIZ);
                sb.append(";");
            }
            if (!Intrinsics.areEqual(this.LIZIZ, str) && !TextUtils.isEmpty(this.LIZIZ)) {
                sb.append(" origin_err_msg=");
                sb.append(this.LIZIZ);
                sb.append(";");
            }
            if (!TextUtils.isEmpty(this.LIZJ)) {
                sb.append(" extra_msg=");
                sb.append(this.LIZJ);
                sb.append(";");
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public ThirdShareError(int i, String str, String str2) {
            this.LIZ = i;
            this.LIZIZ = str;
            this.LIZJ = str2;
        }
    }

    public ShareRespHelper(Activity activity) {
        this.LIZ = activity;
    }

    public final void LIZ(OpenShareResult openShareResult, boolean z) {
        ShareCallbackMob.ShareResult shareResult;
        Intrinsics.checkNotNullParameter(openShareResult, "openShareResult");
        int i = openShareResult.LIZ;
        if (i != 20000) {
            if (i != 20004 && i != 20013) {
                if (i != 20015) {
                    if (openShareResult.LIZJ == 0) {
                        shareResult = ShareCallbackMob.ShareResult.OTHER;
                    } else {
                        shareResult = ShareCallbackMob.ShareResult.PUBLISHING_FAILED;
                    }
                } else {
                    shareResult = ShareCallbackMob.ShareResult.SAVED_DRAFT;
                }
            } else {
                shareResult = ShareCallbackMob.ShareResult.USER_CANCEL;
            }
        } else {
            shareResult = ShareCallbackMob.ShareResult.PUBLISH_SUCCESS;
        }
        new ShareCallbackMob(openShareResult.LIZLLL, openShareResult.LJ).LIZ(shareResult, openShareResult.LIZ, Integer.valueOf(((ThirdShareError) openShareResult.LJI.getValue()).LIZ()), ((ThirdShareError) openShareResult.LJI.getValue()).LIZIZ(), false, openShareResult.LIZJ);
        LIZIZ(openShareResult, z);
    }

    public final void LIZIZ(OpenShareResult openShareResult, boolean z) {
        Share$Request share$RequestLIZ;
        C0LI7 c0li7LJ;
        boolean z2;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(openShareResult, "openShareResult");
        if (!z || (share$RequestLIZ = C544440LGt.LIZ(openShareResult.LIZLLL.getShareRequestBundle())) == null) {
            return;
        }
        ThirdShareError thirdShareError = (ThirdShareError) openShareResult.LJI.getValue();
        ShareContext shareContext = openShareResult.LIZLLL;
        C0LGG c0lgg = openShareResult.LJ;
        if (c0lgg != null) {
            c0li7LJ = c0lgg.LJ();
        } else {
            c0li7LJ = null;
        }
        share$RequestLIZ.openExtraData = c0li7LJ;
        Share$Response share$Response = new Share$Response();
        ((DYBaseResp) share$Response).errorCode = ((Number) thirdShareError.LIZLLL.getValue()).intValue();
        ((DYBaseResp) share$Response).errorMsg = thirdShareError.LIZIZ();
        share$Response.subErrorCode = thirdShareError.LIZ();
        share$Response.state = share$RequestLIZ.mState;
        ((DYBaseResp) share$Response).extras = new Bundle();
        if (c0lgg != null && c0lgg.LIZIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str = "";
        if (z2) {
            Bundle bundle = ((DYBaseResp) share$Response).extras;
            String strLJI = c0lgg.LJI();
            if (strLJI == null) {
                strLJI = "";
            }
            bundle.putString("share_item_id", strLJI);
        }
        if (shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
            ((DYBaseResp) share$Response).errorCode = thirdShareError.LIZ();
            share$Response.responseType = 8;
            ((DYBaseResp) share$Response).errorMsg = thirdShareError.LIZIZ();
            String str2 = shareContext.mClientKey;
            int iLIZ = thirdShareError.LIZ();
            Bundle bundle2 = ((DYBaseRequest) share$RequestLIZ).extras;
            if (bundle2 != null && (string2 = bundle2.getString("style_id", "")) != null) {
                str = string2;
            }
            C0LHO.LIZIZ(iLIZ, str2, str);
            C0LHO.LIZJ(thirdShareError.LIZ(), shareContext.mClientKey, "open_record");
        } else {
            if (share$Response.subErrorCode != 20015) {
                String str3 = shareContext.mClientKey;
                int iLIZ2 = thirdShareError.LIZ();
                Bundle bundle3 = ((DYBaseRequest) share$RequestLIZ).extras;
                if (bundle3 != null && (string = bundle3.getString("style_id", "")) != null) {
                    str = string;
                }
                C0LHO.LIZIZ(iLIZ2, str3, str);
            }
            C0LHO.LIZJ(thirdShareError.LIZ(), shareContext.mClientKey, "share_to_tools");
        }
        Activity activity = this.LIZ;
        if (activity != null) {
            String str4 = share$RequestLIZ.callerLocalEntry;
            if (str4 != null && StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) "com.ss.android.ugc.aweme", false, 2, (Object) null)) {
                Activity activity2 = this.LIZ;
                DmtToast.makeNeutralToast(activity2, activity2.getString(R.string.__res_0x7f116552), 1).show();
                this.LIZ.finish();
                return;
            }
            C0LIT.LIZLLL(activity, share$RequestLIZ, share$Response);
            String className = activity.getComponentName().getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            if (!TextUtils.equals(className, "com.ss.android.ugc.aweme.main.MainActivity") && !TextUtils.equals(className, "com.ss.android.ugc.aweme.splash.SplashActivity")) {
                try {
                    C535900KtF.LJ("OpenPlatform_SHARE_ShareRespHelper", "sendResponse finish SystemShareActivity");
                    activity.finish();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.sha82", "onShareResult", "java/lang/Exception", ProfileManager.VERSION);
                    C535900KtF.LIZJ("OpenPlatform_SHARE_ShareRespHelper", "sendResponse finish SystemShareActivity", e);
                }
            }
        }
    }
}
