package com.ss.android.ugc.aweme.metrics;

import X.C1066960dlL;
import X.C1093580eSH;
import X.C10W6;
import X.C16EO;
import X.C1992407kV;
import X.C1992607kX;
import X.C2025607pr;
import X.C2025707ps;
import X.C2253641D2p;
import X.C8398039t;
import X.InterfaceC1992507kW;
import Y.AObjectS746S0100000_28;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class EnterMusicDetailEvent extends AbsDetailEnterEvent<EnterMusicDetailEvent> {
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public Aweme LJJLIIIJJI;
    public int LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;
    public String LJJLIL;
    public String LJJLJ;
    public int LJJLJLI;
    public String LJJLL;
    public String LJJZ;
    public boolean LJJZZI;
    public String LJJZZIII;
    public String LJL;
    public boolean LJLI;
    public String LJLIIIL;
    public boolean LJLIIL;
    public String LJLIL;
    public boolean LJLILLLLZI;
    public int LJLJI;
    public String LJLJJI;

    public EnterMusicDetailEvent() {
        super("enter_music_detail");
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        String str;
        String str2;
        String str3;
        String[] customizedPropIds;
        String str4;
        LJII();
        String str5 = this.LJJJLZIJ;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("group_id", str5, c1992407kV);
        LJ("music_id", this.LJJL, c1992407kV);
        String str6 = "0";
        if (!this.LJLILLLLZI) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZLLL("is_full_version_music", str);
        LJ("author_id", this.LJJJZ, c1992407kV);
        LJ("request_id", this.LJJLIIIIJ, c1992407kV);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJJLJLI);
        sb.append("");
        LIZLLL("is_reposted", StringBuilderCache.release(sb));
        LIZLLL("repost_from_group_id", this.LJJLL);
        LIZLLL("repost_from_user_id", this.LJJZ);
        appendExtraParams(C1093580eSH.LIZIZ.LJFF().LJ(this.LJJLIIIJJI, null));
        if (C1992607kX.LIZIZ().LIZJ(this.LJJJLZIJ)) {
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        } else if (!TextUtils.isEmpty(this.LJJLIIIJL)) {
            LJ("previous_page", this.LJJLIIIJL, InterfaceC1992507kW.LIZ);
        }
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(this.LJJLIIIIJ);
        }
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZLLL("tab_name", this.LJIJJLI);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLLLLLLLZ)) {
            LJ(this.LJJLIIIJLLLLLLLZ, this.LJJLIIJ, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLJLI)) {
            LJ("playlist_type", this.LJJLIIIJLJLI, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLIL)) {
            LJ("impr_type", this.LJJLIL, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLJ)) {
            LJ("compilation_id", this.LJJLJ, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJ)) {
            LJ("process_id", this.LJJLIIIJ, InterfaceC1992507kW.LIZ);
        }
        LIZLLL("impr_id", this.LJJLIIIIJ);
        if (C1066960dlL.LIZ) {
            LIZLLL("is_fullscreen", ProfileManager.VERSION);
        }
        if (C16EO.LJJIL(this.LIZJ)) {
            if (this.LJJZZI) {
                str4 = "follow";
            } else {
                str4 = "unfollow";
            }
            LIZLLL("relation_type", str4);
            LIZLLL("video_type", this.LJJZZIII);
            LIZLLL("rec_uid", this.LJL);
        }
        if (!this.LJLI) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        LIZLLL("ugc_to_pgc_meta", str2);
        if (!TextUtils.isEmpty(this.LJLIIIL)) {
            LIZLLL("from_group_id", this.LJLIIIL);
        }
        if (!TextUtils.isEmpty(this.LJJII)) {
            LIZLLL("folder_id", this.LJJII);
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            LIZLLL("fast_type", this.LJJIII);
        }
        if (TextUtils.equals(this.LJJJJZI, "click_cover")) {
            LIZLLL("is_hint", String.valueOf(this.LJLIIL ? 1 : 0));
        }
        if (!TextUtils.isEmpty(this.LJLIL)) {
            LIZLLL("from_prop_id", this.LJLIL);
            LIZLLL("prop_id", this.LJLIL);
        }
        if (!TextUtils.isEmpty(this.LJJLI)) {
            LIZLLL("is_pop_music", this.LJJLI);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("from_page", null);
        }
        LIZLLL("aweme_type", String.valueOf(this.LJJLIIIJJIZ));
        if (!TextUtils.isEmpty(this.LJJLIIIJILLIZJL)) {
            LIZLLL("is_music_prop", this.LJJLIIIJILLIZJL);
        }
        if (!TextUtils.isEmpty(this.LJLJJI)) {
            LIZLLL("not_available_reason", this.LJLJJI);
        }
        appendExtraParams(CoCreatorUtils.LIZ(this.LJJIIZ));
        LIZLLL("is_friend_watching", C2253641D2p.LIZIZ.LJJZ(this.LJJLIIIJJI));
        LIZLLL("is_half_screen", String.valueOf(0));
        if ("enter_music_detail".equals(this.LIZ)) {
            LIZLLL("is_from_ad", Integer.toString(this.LJLJI));
        }
        Aweme aweme = this.LJJIIZ;
        if (aweme != null && (customizedPropIds = aweme.getCustomizedPropIds()) != null && customizedPropIds.length == 2) {
            LIZLLL("customized_prop_id", customizedPropIds[1]);
        }
        if (IMProxy.get().getExperimentService().LJJLJLI(this.LJJIIZ, this.LIZJ)) {
            str6 = ProfileManager.VERSION;
        }
        LIZLLL("is_unread_share", str6);
        SchoolService schoolService = SchoolService.INSTANCE;
        Aweme aweme2 = this.LJJLIIIJJI;
        C2025607pr c2025607pr = new C2025607pr();
        c2025607pr.LIZ = this.LIZJ;
        schoolService.LJ(aweme2, new C2025707ps(c2025607pr), new AObjectS746S0100000_28(this, 2));
        Aweme aweme3 = this.LJJLIIIJJI;
        if (aweme3 != null || (aweme3 = this.LJJIIZ) != null) {
            if (aweme3.getAnchorInfo() != null) {
                LJFF("mv_id", AwemeUtilKt.LIZJ(aweme3));
            }
            String str7 = aweme3.duetOriginItemId;
            if (str7 != null && !str7.isEmpty()) {
                LIZLLL("duet_group_id", aweme3.getAid());
                LIZLLL("duet_original_group_id", aweme3.duetOriginItemId);
            }
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (aweme3.aigcInfo != null) {
                if (orNull != null) {
                    String aigcType = orNull.aiCreationService().getAigcType(aweme3.aigcInfo.aigcType);
                    if (TextUtils.isEmpty(aigcType)) {
                        aigcType = orNull.aiCreationService().aigcInfoSourceToAigcType(aweme3.aigcInfo.source);
                    }
                    if (aigcType != null && (aigcType.equals("lora_ai") || aigcType.equals("lora_ai_ugc"))) {
                        str3 = "aigc_role";
                    } else {
                        str3 = "album_pic";
                    }
                    LIZLLL("aigc_create_role_type", str3);
                    LIZLLL("aigc_type", aigcType);
                }
                if (!TextUtils.isEmpty(aweme3.aigcInfo.extra)) {
                    try {
                        String strOptString = new JSONObject(aweme3.aigcInfo.extra).optString("lora_resource_type");
                        LIZLLL("lora_ai_ugc_type", strOptString);
                        String strOptString2 = new JSONObject(aweme3.aigcInfo.extra).optString("resource_type");
                        if (TextUtils.isEmpty(strOptString2)) {
                            LIZLLL("create_format", strOptString);
                        } else {
                            LIZLLL("create_format", strOptString2);
                        }
                        Map<String, String> algorithmLabelMobData = ((UGCFusionResultAlgorithmLabel) GsonUtil.fromJson(new JSONObject(aweme3.aigcInfo.extra).optString("algorithm_label"), UGCFusionResultAlgorithmLabel.class)).getAlgorithmLabelMobData();
                        if (algorithmLabelMobData != null) {
                            for (Map.Entry<String, String> entry : algorithmLabelMobData.entrySet()) {
                                LIZLLL(entry.getKey(), entry.getValue());
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.EnterMusicDetailEvent", "bup", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                LIZLLL("is_sticker_aigc", String.valueOf(aweme3.aigcInfo.isStickerAigc));
                LIZLLL("original_prop_id", aweme3.aigcInfo.originalStickerId);
            }
            if (orNull != null) {
                String effectProvider = orNull.aiCreationService().getEffectProvider(this.LJJLIIIJJI);
                if (!TextUtils.isEmpty(effectProvider)) {
                    LIZLLL("effect_provider", effectProvider);
                }
            }
        }
    }

    public final void LJJJJLL(Aweme aweme) {
        String strValueOf;
        String str;
        String str2;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LJJLIIIJJI = aweme;
            this.LJJLIIIJJIZ = aweme.getAwemeType();
            this.LJJLIIIIJ = C16EO.LJJIJ(aweme);
            this.LJJJLZIJ = aweme.getAid();
            this.LJJJZ = aweme.getAuthorUid();
            if (aweme.getMusic() == null) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(aweme.getMusic().getId());
            }
            this.LJJL = strValueOf;
            this.LJJLIL = C16EO.LJIIJ(aweme);
            if (aweme.getMixInfo() != null) {
                this.LJJLJ = aweme.getMixInfo().mixId;
            }
            this.LJJZZI = C10W6.LJIIL(aweme);
            this.LJJZZIII = C16EO.LJIIL(aweme);
            this.LJL = C16EO.LJIIJJI(aweme);
            this.LJJII = aweme.getFolderId();
            if (aweme.isStory()) {
                if (aweme.getAwemeType() == 0) {
                    str2 = "fast_video";
                } else {
                    str2 = "fast_photo";
                }
                this.LJJIII = str2;
            }
            if (TextUtils.isEmpty(aweme.getStickerIDs())) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            this.LJJLIIIJILLIZJL = str;
            this.LJLJI = CommonAdDataBaseUtils.LJIIIZ(aweme);
        }
    }
}
