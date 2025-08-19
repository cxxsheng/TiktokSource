package com.ss.android.ugc.aweme.openplatform.model;

import X.C0LDZ;
import X.C0LEP;
import X.C0LFG;
import X.C0LFH;
import X.C0LFS;
import X.C0LFW;
import X.C535900KtF;
import X.C543140LBt;
import X.C543620LDp;
import X.C543630LDq;
import X.C543640LDr;
import X.C543650LDs;
import X.C543660LDt;
import X.C543680LDv;
import X.C543690LDw;
import X.C543700LDx;
import X.C543710LDy;
import X.C544110LFm;
import X.C544140LFp;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.DownloadType;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.PrivateStatus;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class Share$Request extends DYBaseRequest {
    public String feature;
    public C544110LFm mAnchorInfo;
    public C544140LFp mMediaContent;
    public C0LEP mMicroAppInfo;
    public int mTargetSceneType;
    public C0LFH shareParam;
    public boolean shareToPublish;
    public ArrayList<String> mHashTagList = new ArrayList<>();
    public boolean newShare = false;
    public int shareToType = 0;

    @Override // com.ss.android.ugc.aweme.openplatform.model.DYBaseRequest, com.bytedance.sdk.account.common.model.BaseReq
    public int getType() {
        return 3;
    }

    public Share$Request() {
    }

    @Override // com.bytedance.sdk.account.common.model.BaseReq
    public boolean checkArgs() {
        C544140LFp c544140LFp = this.mMediaContent;
        if (c544140LFp == null) {
            return false;
        }
        return c544140LFp.LIZ.checkArgs();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        Bundle bundle = ((DYBaseRequest) this).extras;
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    sb.append("=");
                    sb.append(((DYBaseRequest) this).extras.get(str));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public Share$Request(Bundle bundle) {
        fromBundle(bundle);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.model.DYBaseRequest, X.C0LHV, com.bytedance.sdk.account.common.model.BaseReq
    public void fromBundle(Bundle bundle) {
        C0LEP c0lep;
        super.fromBundle(bundle);
        boolean z = false;
        this.mTargetSceneType = bundle.getInt("_aweme_open_sdk_params_target_landpage_scene", 0);
        this.mHashTagList = bundle.getStringArrayList("_aweme_open_sdk_params_hashtag_list");
        this.mMediaContent = C0LFW.LIZ(bundle);
        this.newShare = bundle.getBoolean("_aweme_open_sdk_params_share_new_share", false);
        this.shareParam = C0LFH.LIZ(bundle);
        this.shareToType = bundle.getInt("_aweme_open_sdk_params_share_to_type");
        this.feature = bundle.getString("_aweme_open_sdk_params_feature");
        String string = bundle.getString("_aweme_open_sdk_params_micro_app_info");
        C544110LFm c544110LFm = null;
        try {
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.mo.MicroAppInfo", "uns", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            C535900KtF.LIZLLL("MicroAppInfo", e);
        }
        if (!TextUtils.isEmpty(string)) {
            c0lep = (C0LEP) GsonUtil.fromJson(string, C0LEP.class);
        } else {
            c0lep = null;
        }
        this.mMicroAppInfo = c0lep;
        String string2 = bundle.getString("_aweme_open_sdk_params_anchor_info");
        try {
            if (!TextUtils.isEmpty(string2)) {
                c544110LFm = (C544110LFm) GsonUtil.fromJson(string2, C544110LFm.class);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.mo.anc36", "uns", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.mAnchorInfo = c544110LFm;
        if (bundle.getInt("_aweme_open_sdk_params_target_landpage_scene") == 2) {
            z = true;
        }
        this.shareToPublish = z;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.model.DYBaseRequest, X.C0LHV, com.bytedance.sdk.account.common.model.BaseReq
    public void toBundle(Bundle bundle) {
        int iType;
        super.toBundle(bundle);
        C544140LFp c544140LFp = this.mMediaContent;
        Bundle bundle2 = new Bundle();
        C0LFS c0lfs = c544140LFp.LIZ;
        if (c0lfs != null) {
            c0lfs.serialize(bundle2);
            C0LFS c0lfs2 = c544140LFp.LIZ;
            if (c0lfs2 == null) {
                iType = 0;
            } else {
                iType = c0lfs2.type();
            }
            bundle2.putInt("_aweme_open_sdk_params_media_content_type", iType);
            bundle2.putInt("_aweme_open_sdk_params_media_content_version", 2);
        }
        bundle.putAll(bundle2);
        bundle.putInt("_aweme_open_sdk_params_target_landpage_scene", this.mTargetSceneType);
        bundle.putStringArrayList("_aweme_open_sdk_params_hashtag_list", this.mHashTagList);
        C0LFH c0lfh = this.shareParam;
        if (c0lfh != null) {
            C543710LDy c543710LDy = c0lfh.LIZ;
            if (c543710LDy != null) {
                ArrayList<C543650LDs> arrayList = c543710LDy.LIZ;
                if (arrayList != null && !arrayList.isEmpty()) {
                    bundle.putString("_aweme_open_sdk_params_share_sticker_hashtag_list", GsonUtil.toJson(c543710LDy.LIZ));
                }
                ArrayList<C543630LDq> arrayList2 = c543710LDy.LIZIZ;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    bundle.putString("_aweme_open_sdk_params_share_sticker_mention_list", GsonUtil.toJson(c543710LDy.LIZIZ));
                }
                ArrayList<C543640LDr> arrayList3 = c543710LDy.LIZJ;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    bundle.putString("_aweme_open_sdk_params_share_sticker_custom_list", GsonUtil.toJson(c543710LDy.LIZJ));
                }
                C543680LDv c543680LDv = c543710LDy.LIZLLL;
                if (c543680LDv != null) {
                    bundle.putString("_aweme_open_sdk_params_share_sticker_poi", GsonUtil.toJson(c543680LDv));
                }
                C543690LDw c543690LDw = c543710LDy.LJ;
                if (c543690LDw != null) {
                    bundle.putString("_aweme_open_sdk_params_share_sticker_quick_flash", GsonUtil.toJson(c543690LDw));
                }
            }
            C543700LDx c543700LDx = c0lfh.LIZIZ;
            if (c543700LDx != null) {
                bundle.putString("_aweme_open_sdk_params_share_title", c543700LDx.LIZIZ);
                bundle.putString("_aweme_open_sdk_title_object_short_title", c543700LDx.LIZJ);
                ArrayList<C543660LDt> arrayList4 = c543700LDx.LIZLLL;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    bundle.putString("_aweme_open_sdk_params_share_title_hashtag_list", GsonUtil.toJson(c543700LDx.LIZLLL));
                }
                ArrayList<C543620LDp> arrayList5 = c543700LDx.LJ;
                if (arrayList5 != null && !arrayList5.isEmpty()) {
                    bundle.putString("_aweme_open_sdk_params_share_title_mention_list", GsonUtil.toJson(c543700LDx.LJ));
                }
            }
            C0LFG c0lfg = c0lfh.LIZJ;
            if (c0lfg != null) {
                bundle.putString("_aweme_open_sdk_params_share_music_id", c0lfg.LIZ);
                bundle.putInt("_aweme_open_sdk_params_share_music_start", c0lfg.LIZIZ);
            }
            String str = c0lfh.LIZLLL;
            if (str != null) {
                bundle.putString("_aweme_open_sdk_params_share_daily_h5_path", str);
            }
            String str2 = c0lfh.LJ;
            if (str2 != null) {
                bundle.putString("_aweme_open_sdk_params_share_dialy_bg_url", str2);
            }
            bundle.putInt("_aweme_open_sdk_params_share_dialy_bg_base_color", c0lfh.LJFF);
            bundle.putInt("_aweme_open_sdk_params_share_dialy_bg_complementary_color", c0lfh.LJI);
            if (!TextUtils.isEmpty(c0lfh.LJII)) {
                bundle.putString("_aweme_open_sdk_params_share_poi_id", c0lfh.LJII);
            }
            bundle.putFloat("_aweme_open_sdk_params_daily_scale", c0lfh.LJIIIIZZ.floatValue());
            PrivateStatus privateStatus = c0lfh.LJIIIZ;
            if (privateStatus != null) {
                bundle.putInt("_aweme_open_sdk_params_share_param_private_status", privateStatus.type);
            }
            DownloadType downloadType = c0lfh.LJIIJ;
            if (downloadType != null) {
                bundle.putInt("_aweme_open_sdk_params_share_param_download_type", downloadType.type);
            }
            bundle.putInt("_aweme_open_sdk_params_share_daily_content_type", c0lfh.LJIIJJI);
            C0LDZ c0ldz = c0lfh.LJIIL;
            if (c0ldz != null) {
                bundle.putString("_aweme_open_sdk_params_share_param_effect_object", GsonUtil.toJson(c0ldz));
            }
            C543140LBt c543140LBt = c0lfh.LJIILIIL;
            if (c543140LBt != null) {
                bundle.putString("_aweme_open_sdk_params_share_param_landing_strategy", GsonUtil.toJson(c543140LBt));
            }
        }
        bundle.putBoolean("_aweme_open_sdk_params_share_new_share", this.newShare);
        bundle.putInt("_aweme_open_sdk_params_share_to_type", this.shareToType);
        bundle.putString("_aweme_open_sdk_params_feature", this.feature);
        C0LEP c0lep = this.mMicroAppInfo;
        if (c0lep != null) {
            try {
                bundle.putString("_aweme_open_sdk_params_micro_app_info", GsonUtil.toJson(c0lep));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.mo.MicroAppInfo", "ser6", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C544110LFm c544110LFm = this.mAnchorInfo;
        if (c544110LFm != null) {
            try {
                bundle.putString("_aweme_open_sdk_params_anchor_info", GsonUtil.toJson(c544110LFm));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.mo.anc36", "ser6", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (this.shareToPublish) {
            bundle.putInt("_aweme_open_sdk_params_target_landpage_scene", 2);
        } else {
            bundle.putInt("_aweme_open_sdk_params_target_landpage_scene", 0);
        }
    }
}
