package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.provider;

import X.C030H;
import X.C036U;
import X.C809502zC;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.InteractiveFeatureHelper;
import com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.ugc.aweme.SuggestWords;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class CommonInfoProvider implements ISequenceItemProviderService {
    public static CommonInfoProvider LIZIZ() {
        return new CommonInfoProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService
    public final Collection<C809502zC> LIZ() {
        return C030H.LIZ(TuplesKt.to("v_t", new C036U() { // from class: X.03P7
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
                return Long.valueOf(InteractiveFeatureHelper.LJI(aweme));
            }
        }), TuplesKt.to("type", new C036U() { // from class: X.02zB
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getAwemeType());
            }
        }), TuplesKt.to("score_infos", new C036U() { // from class: X.03Sg
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                String strOptString;
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                JSONObject extraInfoJson = aweme.getExtraInfoJson();
                if (extraInfoJson == null || (strOptString = extraInfoJson.optString("score_infos")) == null) {
                    return "";
                }
                return strOptString;
            }
        }), TuplesKt.to("aid", new C036U() { // from class: X.03Ou
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
                return InteractiveFeatureHelper.LJII(aweme.authorUserId, aweme.getAuthorUid());
            }
        }), TuplesKt.to("mid", new C036U() { // from class: X.03Ot
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (aweme.getMusic() == null) {
                    return "";
                }
                InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
                Music music = aweme.getMusic();
                Intrinsics.checkNotNull(music);
                Music music2 = aweme.getMusic();
                Intrinsics.checkNotNull(music2);
                return InteractiveFeatureHelper.LJII(music.getMid(), Long.valueOf(music2.getId()));
            }
        }), TuplesKt.to("challenge_id", new C036U() { // from class: X.0FhY
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<Challenge> challengeList = aweme.getChallengeList();
                if (challengeList != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(challengeList, 10));
                    Iterator<T> it = challengeList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Challenge) it.next()).getCid());
                    }
                    return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                return null;
            }
        }), TuplesKt.to("challenge_ids", new C036U() { // from class: X.0Fh1
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<Challenge> challengeList = aweme.getChallengeList();
                if (challengeList != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(challengeList, 10));
                    Iterator<T> it = challengeList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Challenge) it.next()).getCid());
                    }
                    return arrayList;
                }
                return null;
            }
        }), TuplesKt.to("challenge_names", new C036U() { // from class: X.0FhZ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                List<Challenge> challengeList = aweme.getChallengeList();
                if (challengeList != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(challengeList, 10));
                    Iterator<T> it = challengeList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Challenge) it.next()).getChallengeName());
                    }
                    return arrayList;
                }
                return null;
            }
        }), TuplesKt.to("biz", new C036U() { // from class: X.0Fka
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return tab;
            }
        }), TuplesKt.to("follow_up_type", new C036U() { // from class: X.0Fh6
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getFollowUpType();
            }
        }), TuplesKt.to("guide_btn_type", new C036U() { // from class: X.0Fhw
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getGuideBtnType());
            }
        }), TuplesKt.to("user_digged", new C036U() { // from class: X.0Fhi
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getUserDigg());
            }
        }), TuplesKt.to("react_from", new C036U() { // from class: X.0FhF
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getReactFrom();
            }
        }), TuplesKt.to("react_origin", new C036U() { // from class: X.0FjA
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getReactOrigin();
            }
        }), TuplesKt.to("show_sticker_guide", new C036U() { // from class: X.0Fis
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.showStickerGuide);
            }
        }), TuplesKt.to("react_origin", new C036U() { // from class: X.0FjT
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getReactOrigin();
            }
        }), TuplesKt.to("mute_switch", new C036U() { // from class: X.0Fhk
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getMuteSwitch());
            }
        }), TuplesKt.to("distribute_type", new C036U() { // from class: X.0Fht
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getDistributeType());
            }
        }), TuplesKt.to("is_effect_selected", new C036U() { // from class: X.0Fil
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.selectedAsEffectCover);
            }
        }), TuplesKt.to("collection_corner_mark", new C036U() { // from class: X.02zc
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.collectionCornerMark);
            }
        }), TuplesKt.to("mentioned_item_status", new C036U() { // from class: X.0Fhc
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getMentionItemStatus());
            }
        }), TuplesKt.to("rate", new C036U() { // from class: X.0Fho
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getRate());
            }
        }), TuplesKt.to("is_hash_tag", new C036U() { // from class: X.0Fih
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isHashTag());
            }
        }), TuplesKt.to("aweme_type", new C036U() { // from class: X.02zA
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getAwemeType());
            }
        }), TuplesKt.to("is_ecom_aweme", new C036U() { // from class: X.032p
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isEcomAweme());
            }
        }), TuplesKt.to("learning_card_type", new C036U() { // from class: X.0Fi3
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.learningCardType);
            }
        }), TuplesKt.to("external_video_type", new C036U() { // from class: X.0Fhg
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getExternalType());
            }
        }), TuplesKt.to("is_study_content", new C036U() { // from class: X.0Fin
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isStudyContent);
            }
        }), TuplesKt.to("ad_aweme_source", new C036U() { // from class: X.0Fh3
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getAdAwemeSource());
            }
        }), TuplesKt.to("cmt_swt", new C036U() { // from class: X.0FiT
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isCmtSwt());
            }
        }), TuplesKt.to("is_pgcshow", new C036U() { // from class: X.0Fh5
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isPgcShow());
            }
        }), TuplesKt.to("collect_stat", new C036U() { // from class: X.0Fhm
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getCollectStatus());
            }
        }), TuplesKt.to("scenario", new C036U() { // from class: X.0Fh4
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getScenario());
            }
        }), TuplesKt.to("law_critical_country", new C036U() { // from class: X.0FiX
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isLawCriticalCountry());
            }
        }), TuplesKt.to("can_play", new C036U() { // from class: X.0FiY
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isCanPlay());
            }
        }), TuplesKt.to("item_comment_settings", new C036U() { // from class: X.0Fhp
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getCommentSetting());
            }
        }), TuplesKt.to("item_react", new C036U() { // from class: X.0Fhq
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getReactSetting());
            }
        }), TuplesKt.to("item_duet", new C036U() { // from class: X.0Fhr
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getDuetSetting());
            }
        }), TuplesKt.to("disable_relation_bar", new C036U() { // from class: X.0Fhs
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getDisableRelationBar());
            }
        }), TuplesKt.to("stickers", new C036U() { // from class: X.0FjN
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getStickerIDs();
            }
        }), TuplesKt.to("take_down_reason", new C036U() { // from class: X.0Fhv
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getTakeDownReason());
            }
        }), TuplesKt.to("forward_item_id", new C036U() { // from class: X.0FjP
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getForwardItemId();
            }
        }), TuplesKt.to("group_id", new C036U() { // from class: X.0FjR
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getGroupId();
            }
        }), TuplesKt.to("forward_comment_id", new C036U() { // from class: X.0FjU
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getForwardCommentId();
            }
        }), TuplesKt.to("pre_forward_id", new C036U() { // from class: X.0FjX
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getForwardGroupId();
            }
        }), TuplesKt.to("prevent_download", new C036U() { // from class: X.0FiK
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isPreventDownload());
            }
        }), TuplesKt.to("region", new C036U() { // from class: X.0Fj8
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getRegion();
            }
        }), TuplesKt.to("is_prohibited", new C036U() { // from class: X.0FiN
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isProhibited());
            }
        }), TuplesKt.to("is_ogc", new C036U() { // from class: X.0FiP
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isOgcAweme());
            }
        }), TuplesKt.to("is_horizontal", new C036U() { // from class: X.0FiQ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isHorizontal());
            }
        }), TuplesKt.to("live_reason", new C036U() { // from class: X.0FjD
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getLiveReaSon();
            }
        }), TuplesKt.to("image_comment_id", new C036U() { // from class: X.0FhB
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getImageCommentId();
            }
        }), TuplesKt.to("video_feed_tag", new C036U() { // from class: X.0FjF
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getVideoFeedTag();
            }
        }), TuplesKt.to("is_preview", new C036U() { // from class: X.0FiU
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isPreview());
            }
        }), TuplesKt.to("is_familiar", new C036U() { // from class: X.0FiV
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isFamiliar());
            }
        }), TuplesKt.to("need_mark_friend", new C036U() { // from class: X.0FiW
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isNeedMarkFriend());
            }
        }), TuplesKt.to("nearby_fresh_label", new C036U() { // from class: X.0FjI
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getNearbyHotLabel();
            }
        }), TuplesKt.to("nearby_item_info", new C036U() { // from class: X.0FjJ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getNearbyItemInfo();
            }
        }), TuplesKt.to("suggest_words", new C036U() { // from class: X.03O9
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                SuggestWords suggestWords = aweme.getSuggestWords();
                if (suggestWords != null) {
                    return suggestWords.suggestWords;
                }
                return null;
            }
        }), TuplesKt.to("is_familiar", new C036U() { // from class: X.0Fia
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isFamiliar());
            }
        }), TuplesKt.to("without_watermark", new C036U() { // from class: X.0Fiw
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.downloadWithoutWatermark);
            }
        }), TuplesKt.to("related_live_create_time", new C036U() { // from class: X.0FiE
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Long.valueOf(aweme.relatedLiveCreateTime);
            }
        }), TuplesKt.to("hide_mix_entry", new C036U() { // from class: X.0Fid
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.getHideMixEntry());
            }
        }), TuplesKt.to("is_story", new C036U() { // from class: X.034H
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isStory());
            }
        }), TuplesKt.to("city", new C036U() { // from class: X.0FjO
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getCity();
            }
        }), TuplesKt.to("story_ttl", new C036U() { // from class: X.0Fhx
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getStoryTtl());
            }
        }), TuplesKt.to("story_ttl_label", new C036U() { // from class: X.0FjS
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getStoryTtlLabel();
            }
        }), TuplesKt.to("has_insert_create_time", new C036U() { // from class: X.0FjV
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getHasInsertCreateTime();
            }
        }), TuplesKt.to("boost_status", new C036U() { // from class: X.0FhQ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.boostStatus);
            }
        }), TuplesKt.to("enable_top_view", new C036U() { // from class: X.0FiM
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isEnableTopView());
            }
        }), TuplesKt.to("is_first_video", new C036U() { // from class: X.0FiO
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isFirstVideo());
            }
        }), TuplesKt.to("promotion_raw_data", new C036U() { // from class: X.0Fjg
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.promotionData;
            }
        }), TuplesKt.to("replay_data", new C036U() { // from class: X.0Fjk
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.replayData;
            }
        }), TuplesKt.to("is_top", new C036U() { // from class: X.0Fhh
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getIsTop());
            }
        }), TuplesKt.to("live_author_label_style", new C036U() { // from class: X.0Fhj
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getLiveAuthorLabelStyle());
            }
        }), TuplesKt.to("label_origin_author_text", new C036U() { // from class: X.0FjE
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getLabelOriginAuthorText();
            }
        }), TuplesKt.to("label_music_starter_text", new C036U() { // from class: X.0FjG
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getLabelMusicStarterText();
            }
        }), TuplesKt.to("distance_in_awmeme", new C036U() { // from class: X.0FjH
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getDistance();
            }
        }), TuplesKt.to("distance_type", new C036U() { // from class: X.0Fhl
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getDistanceType());
            }
        }), TuplesKt.to("anchor_show_distance_tag", new C036U() { // from class: X.0Fhn
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getAnchorShowDistanceTag());
            }
        }), TuplesKt.to("none_nearby_toast", new C036U() { // from class: X.0FjK
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getNoneNearbyToast();
            }
        }), TuplesKt.to("landing_page", new C036U() { // from class: X.0FhD
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getLandingPage();
            }
        }), TuplesKt.to("is_ads", new C036U() { // from class: X.02zH
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isAd());
            }
        }), TuplesKt.to("is_vr", new C036U() { // from class: X.0Fib
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isVr());
            }
        }), TuplesKt.to("is_relieve", new C036U() { // from class: X.03DX
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isRelieve());
            }
        }), TuplesKt.to("is_chime_video", new C036U() { // from class: X.03DY
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isOnTimeVideo());
            }
        }), TuplesKt.to("ad_schedule", new C036U() { // from class: X.0FjL
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getAdSchedule();
            }
        }), TuplesKt.to("is_effect_designer", new C036U() { // from class: X.0Fie
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isEffectDesigner());
            }
        }), TuplesKt.to("is_fantasy", new C036U() { // from class: X.0Fh8
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isFantasy());
            }
        }), TuplesKt.to("with_promotional_music", new C036U() { // from class: X.0Fif
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isWithPromotionalMusic());
            }
        }), TuplesKt.to("star_recommend_tag", new C036U() { // from class: X.0FjW
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getStarRecommendTag();
            }
        }), TuplesKt.to("ad_order_id", new C036U() { // from class: X.0FjY
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getAdOrderId();
            }
        }), TuplesKt.to("activity_id", new C036U() { // from class: X.0Fj7
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getActivityId();
            }
        }), TuplesKt.to("new_source_type", new C036U() { // from class: X.0Fj9
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getNewSourceType();
            }
        }), TuplesKt.to("new_source_id", new C036U() { // from class: X.0FjB
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getNewSourceId();
            }
        }), TuplesKt.to("recommend_card_type", new C036U() { // from class: X.0Fhe
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getRecommendCardType());
            }
        }), TuplesKt.to("exposure_text_on_cover", new C036U() { // from class: X.0FjC
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getExposureTextOnCover();
            }
        }), TuplesKt.to("have_dashboard", new C036U() { // from class: X.0FiR
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isHaveDashboard());
            }
        }), TuplesKt.to("live_window_show_time", new C036U() { // from class: X.0Fh2
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Long.valueOf(aweme.getLiveWindowShowTime());
            }
        }), TuplesKt.to("is_live_replay", new C036U() { // from class: X.0FiL
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isLiveReplay());
            }
        }), TuplesKt.to("new_label", new C036U() { // from class: X.0Fhb
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getNewLabel());
            }
        }), TuplesKt.to("live_id", new C036U() { // from class: X.0Fhd
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Long.valueOf(aweme.getLiveId());
            }
        }), TuplesKt.to("new_label", new C036U() { // from class: X.0Fhf
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getNewLabel());
            }
        }), TuplesKt.to("desc_language", new C036U() { // from class: X.0Fh9
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getDescLanguage();
            }
        }), TuplesKt.to("has_vs_entry", new C036U() { // from class: X.0FiS
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.hasVisionSearchEntry());
            }
        }), TuplesKt.to("minor_icon", new C036U() { // from class: X.0Fi4
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.teenPublishIconType);
            }
        }), TuplesKt.to("minor_source_type", new C036U() { // from class: X.0Fi5
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.teenItemSourceType);
            }
        }), TuplesKt.to("is_card_mode", new C036U() { // from class: X.0FhC
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getIsCardMode();
            }
        }), TuplesKt.to("minor_collect_status", new C036U() { // from class: X.0Fi7
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.teenCollectStatus);
            }
        }), TuplesKt.to("minor_libfinsert_task_id", new C036U() { // from class: X.0Fk4
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.teenForceInsertId;
            }
        }), TuplesKt.to("minor_boost_history_id", new C036U() { // from class: X.0Fk7
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.teenBoostId;
            }
        }), TuplesKt.to("minor_search_tag", new C036U() { // from class: X.0Fk9
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.teenSearchTag;
            }
        }), TuplesKt.to("is_subscribe_viewed", new C036U() { // from class: X.0FkC
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.isSubscribeViewed;
            }
        }), TuplesKt.to("need_vs_entry", new C036U() { // from class: X.0FiZ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.needVisionSearchEntry());
            }
        }), TuplesKt.to("exposure_cover_text", new C036U() { // from class: X.0FhE
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getExposureCoverText();
            }
        }), TuplesKt.to("exposure_detail_text", new C036U() { // from class: X.0FhG
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getExposureDetailText();
            }
        }), TuplesKt.to("is_force_placed", new C036U() { // from class: X.0Fic
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.getIsForcePlaced());
            }
        }), TuplesKt.to("origin_text_desc", new C036U() { // from class: X.0FjM
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getOriginTextDesc();
            }
        }), TuplesKt.to("nearby_level", new C036U() { // from class: X.0Fhu
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.getNearbyLevel());
            }
        }), TuplesKt.to("live_type", new C036U() { // from class: X.0FjQ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getLiveType();
            }
        }), TuplesKt.to("report_action", new C036U() { // from class: X.0Fig
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isReportAction());
            }
        }), TuplesKt.to("is_teen_video", new C036U() { // from class: X.0FiJ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.teenVideo);
            }
        }), TuplesKt.to("duration", new C036U() { // from class: X.0Fj6
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.duration;
            }
        }), TuplesKt.to("sort_label", new C036U() { // from class: X.0FjZ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.sortLabel;
            }
        }), TuplesKt.to("author_user_id", new C036U() { // from class: X.03CF
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.authorUserId;
            }
        }), TuplesKt.to("bodydance_score", new C036U() { // from class: X.0FhR
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.bodydanceScore;
            }
        }), TuplesKt.to("vr_type", new C036U() { // from class: X.0FhT
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.vrType;
            }
        }), TuplesKt.to("segment_longitudes", new C036U() { // from class: X.0Fjh
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.segmentLongitudes;
            }
        }), TuplesKt.to("segment_latitudes", new C036U() { // from class: X.0Fjl
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.segmentLatitudes;
            }
        }), TuplesKt.to("open_platform_name", new C036U() { // from class: X.0Fjq
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.openPlatformName;
            }
        }), TuplesKt.to("simple_promotions", new C036U() { // from class: X.0Fjt
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.simplePromotions;
            }
        }), TuplesKt.to("simple_shop_seeding", new C036U() { // from class: X.0Fjx
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.simpleShopSeeding;
            }
        }), TuplesKt.to("with_survey", new C036U() { // from class: X.0Fjz
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.withSurvey;
            }
        }), TuplesKt.to("item_stitch", new C036U() { // from class: X.0FhV
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.itemStitch;
            }
        }), TuplesKt.to("media_simid", new C036U() { // from class: X.0FhX
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.mediaSimid;
            }
        }), TuplesKt.to("media_similar_id", new C036U() { // from class: X.0Fir
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.mediaSimilarId;
            }
        }), TuplesKt.to("is_text_mode", new C036U() { // from class: X.0Fit
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.isTextMode;
            }
        }), TuplesKt.to("is_in_scope", new C036U() { // from class: X.0FkD
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.isInScope;
            }
        }), TuplesKt.to("is_creator", new C036U() { // from class: X.0FkH
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.isCreator;
            }
        }), TuplesKt.to("vs_distribute_type", new C036U() { // from class: X.0FiD
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.vsDistributeType);
            }
        }), TuplesKt.to("horizontal_type", new C036U() { // from class: X.032v
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.horizontalType;
            }
        }), TuplesKt.to("duet_origin_item_id", new C036U() { // from class: X.0FkQ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.duetOriginItemId;
            }
        }), TuplesKt.to("guide_btn_text", new C036U() { // from class: X.0FkS
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.guideBtnText;
            }
        }), TuplesKt.to("guide_btn_config", new C036U() { // from class: X.0FkT
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.guideBtnConfig;
            }
        }), TuplesKt.to("guide_btn_schema", new C036U() { // from class: X.0FkV
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.guideBtnSchema;
            }
        }), TuplesKt.to("is_meteor", new C036U() { // from class: X.0FiI
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.isMeteor);
            }
        }), TuplesKt.to("has_viewed", new C036U() { // from class: X.0FhP
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.hasViewed);
            }
        }), TuplesKt.to("share_from", new C036U() { // from class: X.0Fja
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.shareFrom;
            }
        }), TuplesKt.to("item_share", new C036U() { // from class: X.0Fii
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.itemShare;
            }
        }), TuplesKt.to("story_source_type", new C036U() { // from class: X.0Fij
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.storySourceType;
            }
        }), TuplesKt.to("is_karaoke", new C036U() { // from class: X.0Fji
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.isKaraoke;
            }
        }), TuplesKt.to("geohash", new C036U() { // from class: X.0Fjm
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.geohash;
            }
        }), TuplesKt.to("digg_btn_type", new C036U() { // from class: X.0Fjo
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.diggBtnType;
            }
        }), TuplesKt.to("quick_comment_type", new C036U() { // from class: X.0Fjr
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.quickCommentType;
            }
        }), TuplesKt.to("show_social_tag_arraw", new C036U() { // from class: X.0Fju
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.showSocialTagArraw;
            }
        }), TuplesKt.to("story_section_id", new C036U() { // from class: X.0Fjy
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.storySectionId;
            }
        }), TuplesKt.to("libfinsert_task_id", new C036U() { // from class: X.0Fk0
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.libfinsertTaskId;
            }
        }), TuplesKt.to("boost_history_id", new C036U() { // from class: X.0Fk3
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.boostHistoryId;
            }
        }), TuplesKt.to("recom_info", new C036U() { // from class: X.0Fk5
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.relatedRecomFeedback;
            }
        }), TuplesKt.to("comment_aggregation", new C036U() { // from class: X.0FiA
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.commentAggregation);
            }
        }), TuplesKt.to("search_impr", new C036U() { // from class: X.0Fiu
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.searchLogFromServer;
            }
        }), TuplesKt.to("fans_group_dig_count", new C036U() { // from class: X.0FiB
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Long.valueOf(aweme.fansGroupDigCount);
            }
        }), TuplesKt.to("recommend_info", new C036U() { // from class: X.0FkK
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.recommendInfo;
            }
        }), TuplesKt.to("duet_aggregate_in_music_tab", new C036U() { // from class: X.0FkM
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.duetAggregateInMusicTab;
            }
        }), TuplesKt.to("is_duet_sing", new C036U() { // from class: X.0FkP
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.isDuetSing;
            }
        }), TuplesKt.to("is_template_author_self", new C036U() { // from class: X.0FkR
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.isTemplateAuthorSelf;
            }
        }), TuplesKt.to("no_selected_music", new C036U() { // from class: X.0Fj0
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.noSelectedMusic;
            }
        }), TuplesKt.to("addic_info", new C036U() { // from class: X.0FkU
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.addicInfo;
            }
        }), TuplesKt.to("is_multi_content", new C036U() { // from class: X.0Fj3
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.isMultiContent;
            }
        }), TuplesKt.to("category_da", new C036U() { // from class: X.0Fj4
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.categoryDa;
            }
        }), TuplesKt.to("show_music_collect_button", new C036U() { // from class: X.0Fjb
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.showMusicCollectButton;
            }
        }), TuplesKt.to("music_display_mapping_title", new C036U() { // from class: X.0Fjd
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.musicDisplayMappingTitle;
            }
        }), TuplesKt.to("fullscreen_strategy", new C036U() { // from class: X.0Fje
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.fullscreenStrategy;
            }
        }), TuplesKt.to("web_raw_data", new C036U() { // from class: X.0Fjf
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.webRawData;
            }
        }), TuplesKt.to("extra_info", new C036U() { // from class: X.0Fjj
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.extraInfo;
            }
        }), TuplesKt.to("press_panel_info", new C036U() { // from class: X.0Fjn
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.pressPanelInfo;
            }
        }), TuplesKt.to("recall_type", new C036U() { // from class: X.0FhA
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.getRecallType();
            }
        }), TuplesKt.to("knowledge_extra", new C036U() { // from class: X.0Fjs
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.knowledgeExtra;
            }
        }), TuplesKt.to("item_pitaya_param", new C036U() { // from class: X.0Fjv
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.itemPitayaParam;
            }
        }), TuplesKt.to("feed_item_pitaya_param", new C036U() { // from class: X.0Fk1
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.feedItemPitayaParam;
            }
        }), TuplesKt.to("is_collects_selected", new C036U() { // from class: X.0Fh7
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.existsInCollectionFolder());
            }
        }), TuplesKt.to("music_guidance_tag_list", new C036U() { // from class: X.0Fk6
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.musicGuidanceTagList;
            }
        }), TuplesKt.to("story_ttl_minute", new C036U() { // from class: X.0Fi9
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.storyTtlMinute);
            }
        }), TuplesKt.to("user_digged_emoji", new C036U() { // from class: X.0FhK
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Long.valueOf(aweme.userDiggedEmoji);
            }
        }), TuplesKt.to("ip_attribution", new C036U() { // from class: X.0FkE
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.ipAttribution;
            }
        }), TuplesKt.to("xigua_extra_info", new C036U() { // from class: X.0FkI
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.xiguaExtraInfo;
            }
        }), TuplesKt.to("is_origin_text", new C036U() { // from class: X.0Fiv
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isOriginText);
            }
        }), TuplesKt.to("show_collect_hint", new C036U() { // from class: X.0FhL
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.showCollectHint);
            }
        }), TuplesKt.to("is_image_beat", new C036U() { // from class: X.0Fix
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isImageBeat);
            }
        }), TuplesKt.to("cf_item_type", new C036U() { // from class: X.0342
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.cfItemType);
            }
        }), TuplesKt.to("listen_video_status", new C036U() { // from class: X.0FhO
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Long.valueOf(aweme.listenVideoStatus);
            }
        }), TuplesKt.to("wanna_item_order", new C036U() { // from class: X.0FiH
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.itemOrder);
            }
        }), TuplesKt.to("is_life_item", new C036U() { // from class: X.032w
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isLifeItem);
            }
        }), TuplesKt.to("preview_title", new C036U() { // from class: X.0FkY
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.previewTitle;
            }
        }), TuplesKt.to("preview_video_status", new C036U() { // from class: X.0Fhy
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.previewVideoStatus);
            }
        }), TuplesKt.to("now_post_type", new C036U() { // from class: X.037o
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.nowPostType);
            }
        }), TuplesKt.to("fast_comment", new C036U() { // from class: X.0FhS
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.fastComment);
            }
        }), TuplesKt.to("item_mask_status", new C036U() { // from class: X.0Fi1
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.itemMaskStatus);
            }
        }), TuplesKt.to("show_mix_collect_hint", new C036U() { // from class: X.0Fik
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.showMixCollectHint);
            }
        }), TuplesKt.to("author_mask_tag", new C036U() { // from class: X.0FhI
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Long.valueOf(aweme.authorMaskTag);
            }
        }), TuplesKt.to("user_cert_label", new C036U() { // from class: X.0Fi6
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.userCertLabel);
            }
        }), TuplesKt.to("from_placer_insert", new C036U() { // from class: X.0FhU
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.fromPlacerInsert);
            }
        }), TuplesKt.to("is_share_post", new C036U() { // from class: X.0Fip
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isSharePost);
            }
        }), TuplesKt.to("has_business_prop", new C036U() { // from class: X.0Fi8
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.hasBusinessProp);
            }
        }), TuplesKt.to("user_recommend_status", new C036U() { // from class: X.0Fiq
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.userRecommendStatus;
            }
        }), TuplesKt.to("tts_id_list", new C036U() { // from class: X.0Fk8
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.ttsIdList;
            }
        }), TuplesKt.to("ref_tts_id_list", new C036U() { // from class: X.0FkA
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.refTtsIdList;
            }
        }), TuplesKt.to("voice_modify_id_list", new C036U() { // from class: X.0FkF
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.voiceModifyIdList;
            }
        }), TuplesKt.to("ref_voice_modify_id_list", new C036U() { // from class: X.0FkJ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.refVoiceModifyIdList;
            }
        }), TuplesKt.to("authentication_token", new C036U() { // from class: X.0FkN
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.authenticationToken;
            }
        }), TuplesKt.to("is_item_rounded_corner", new C036U() { // from class: X.0Fiy
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isItemRoundedCorner);
            }
        }), TuplesKt.to("shoot_camera_source", new C036U() { // from class: X.0FhM
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.shootCameraSource);
            }
        }), TuplesKt.to("has_ecom_goods_card", new C036U() { // from class: X.0FhN
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.hasEcomGoodsCard);
            }
        }), TuplesKt.to("is_moment_from_cache", new C036U() { // from class: X.0Fj1
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isMomentFromCache);
            }
        }), TuplesKt.to("eco_system_question", new C036U() { // from class: X.0FkW
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.ecoSystemQuestion;
            }
        }), TuplesKt.to("low_active_recommend_share_score_rate", new C036U() { // from class: X.0Fha
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Double.valueOf(aweme.lowActiveRecommendShareScoreRate);
            }
        }), TuplesKt.to("ecom_video_business_params", new C036U() { // from class: X.0FkZ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.ecomVideoBusinessParams;
            }
        }), TuplesKt.to("is_gov_media_feed_component_ctrl", new C036U() { // from class: X.0Fhz
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.isGovMediaFeedComponentCtrl);
            }
        }), TuplesKt.to("is_high_share_rate_feed", new C036U() { // from class: X.0Fi0
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.isHighShareRateFeed);
            }
        }), TuplesKt.to("image_crop_ctrl", new C036U() { // from class: X.0FhH
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.imageCropCtrl);
            }
        }), TuplesKt.to("is_slides_beat", new C036U() { // from class: X.0Fi2
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.isSlidesBeat);
            }
        }), TuplesKt.to("is_slides", new C036U() { // from class: X.0Fim
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isSlides);
            }
        }), TuplesKt.to("slides_music_beats", new C036U() { // from class: X.0Fjp
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.slidesMusicBeats;
            }
        }), TuplesKt.to("media_type", new C036U() { // from class: X.032e
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.mediaType);
            }
        }), TuplesKt.to("host_raw_data", new C036U() { // from class: X.0Fjw
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.hostRawData;
            }
        }), TuplesKt.to("is_host", new C036U() { // from class: X.0Fio
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isHost);
            }
        }), TuplesKt.to("item_expand_data", new C036U() { // from class: X.0Fk2
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.itemExpandData;
            }
        }), TuplesKt.to("dark_watermark_effect", new C036U() { // from class: X.0FhW
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.darkWatermarkEffect);
            }
        }), TuplesKt.to("activity_video_type", new C036U() { // from class: X.0FhJ
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Long.valueOf(aweme.activityVideoType);
            }
        }), TuplesKt.to("create_scale_type", new C036U() { // from class: X.0FkB
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.createScaleType;
            }
        }), TuplesKt.to("collect_wait2see_btn_text", new C036U() { // from class: X.0FkG
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.collectWait2seeBtnText;
            }
        }), TuplesKt.to("is_im_shared_uid_rec", new C036U() { // from class: X.0FiC
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.isImSharedUidRec);
            }
        }), TuplesKt.to("im_shared_uid_list", new C036U() { // from class: X.0FkL
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.imSharedUidList;
            }
        }), TuplesKt.to("raw_comment_data", new C036U() { // from class: X.0FkO
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.rawCommentData;
            }
        }), TuplesKt.to("is_image_beat_loop", new C036U() { // from class: X.0Fiz
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.isImageBeatLoop);
            }
        }), TuplesKt.to("feed_label_show", new C036U() { // from class: X.0FiF
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.feedLabelShow);
            }
        }), TuplesKt.to("feed_button_show", new C036U() { // from class: X.0FiG
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Integer.valueOf(aweme.feedButtonShow);
            }
        }), TuplesKt.to("enable_affinity_fast_comment", new C036U() { // from class: X.0Fj2
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.enableAffinityFastComment);
            }
        }), TuplesKt.to("chime_info", new C036U() { // from class: X.0FkX
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.chimeInfo;
            }
        }), TuplesKt.to("guide_btn_can_share_to_group", new C036U() { // from class: X.0Fj5
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Boolean.valueOf(aweme.guideBtnCanShareToGroup);
            }
        }), TuplesKt.to("video_ecom_search_card_info", new C036U() { // from class: X.0Fjc
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return aweme.videoEcomSearchCardInfo;
            }
        }), TuplesKt.to("is_commerce_unconsumed", new C036U() { // from class: X.03PF
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                JSONObject extraInfoJson;
                Room roomLIZ;
                String str;
                JSONObject jSONObjectOrNull;
                String strOptString;
                JSONObject jSONObjectOrNull2;
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                int i = 1;
                if (!aweme.isAd() && (((extraInfoJson = aweme.getExtraInfoJson()) == null || extraInfoJson.optInt("static_com_level") != 1) && ((roomLIZ = AwemeUtilsKt.LIZ(aweme)) == null || (str = roomLIZ.itemExplicitInfo) == null || (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str)) == null || (strOptString = jSONObjectOrNull.optString("client_targets_rec_info")) == null || (jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(strOptString)) == null || jSONObjectOrNull2.optInt("live_com_survey_is_com_flag") != 1))) {
                    i = 0;
                }
                return Integer.valueOf(i);
            }
        }));
    }
}
