package com.bytedance.ies.ugc.aweme.photos.model;

import X.AbstractC1336480km3;
import X.C0UPX;
import X.C1672990tWo;
import X.C1678930tgO;
import X.InterfaceC1067450dm8;
import X.InterfaceC1673010tWq;
import X.InterfaceC1678950tgQ;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesDetailParamsProxy implements InterfaceC1678950tgQ {
    public static final C1678930tgO Companion = new C1678930tgO();
    public static final String[] intentKeys = {"enter_from", "id", "page_data_prefix_player_key", "page_data_prefix_position", "page_data_prefix_image_height", "previous_page", "page_data_prefix_page_type", "page_data_prefix_follow_from", "page_data_prefix_follow_from_pre", "bgm_mute", "page_data_prefix_video_comment_page_param", "page_data_prefix_bitmap", "page_data_prefix_referrer_track_node", "enter_method", "page_data_prefix_is_pull_down_closeable", "enable_photo_auto_play", "page_data_prefix_stop_by_drag", "page_data_prefix_need_mob_video_play", "page_data_prefix_need_mob_video_play_finish", "page_data_prefix_search_params", "page_data_prefix_transition_animation_type", "page_data_prefix_enter_locate", "page_data_prefix_video_progress", "page_data_prefix_extra_bundle", "page_data_prefix_music_position", "page_data_prefix_last_scene_token", "page_data_prefix_image_width", "page_data_prefix_image_location", "page_data_prefix_mob_extra_bundle", "page_data_prefix_disable_scale_in_enter_anim", "page_data_prefix_cover_bitmap", "page_data_prefix_keep_pause", "change_bgm_mute_with_photo_auto_play", "page_data_prefix_hash_tag_from_group_id", "page_data_prefix_photos_state_detail_config"};
    public final SlidesDetailParams origin;

    @JvmStatic
    public static final Builder builder() {
        Companion.getClass();
        return C1678930tgO.LIZIZ();
    }

    @Override // X.InterfaceC1678950tgQ
    public void update() {
        updateToBundle(this.origin.getOriginBundle());
    }

    public static class Builder extends AbstractC1336480km3 {
        public Builder() {
            this(0);
        }

        public final String LIZ() {
            Bundle bundle = this.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            return bundle.getString(SlidesDetailParamsProxy.intentKeys[0]);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(Bundle bundle) {
            super(bundle, "");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        public final void LJII(int i) {
            Bundle bundle = this.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle.putInt(SlidesDetailParamsProxy.intentKeys[7], i);
        }

        public final void LJIIJ(int i) {
            Bundle bundle = this.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle.putInt(SlidesDetailParamsProxy.intentKeys[6], i);
        }

        public final void LJIIJJI(int i) {
            Bundle bundle = this.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle.putInt(SlidesDetailParamsProxy.intentKeys[3], i);
        }

        public /* synthetic */ Builder(int i) {
            this(new Bundle());
        }

        public final void LIZIZ(boolean z) {
            Bundle bundle = this.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle.putBoolean(SlidesDetailParamsProxy.intentKeys[32], z);
        }

        public final void LIZJ(Bundle bundle) {
            Bundle bundle2 = this.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle2.putBundle(SlidesDetailParamsProxy.intentKeys[28], bundle);
        }

        public final void LIZLLL(String str) {
            if (str != null) {
                Bundle bundle = this.LIZ;
                SlidesDetailParamsProxy.Companion.getClass();
                bundle.putString(SlidesDetailParamsProxy.intentKeys[1], str);
            }
        }

        public final void LJFF(boolean z) {
            Bundle bundle = this.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle.putBoolean(SlidesDetailParamsProxy.intentKeys[15], z);
        }

        public final void LJI(String str) {
            if (str != null) {
                Bundle bundle = this.LIZ;
                SlidesDetailParamsProxy.Companion.getClass();
                bundle.putString(SlidesDetailParamsProxy.intentKeys[13], str);
            }
        }

        public final void LJIIIIZZ(int i) {
            Bundle bundle = this.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle.putInt(SlidesDetailParamsProxy.intentKeys[8], i);
        }

        public final void LJIIIZ(boolean z) {
            Bundle bundle = this.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle.putBoolean(SlidesDetailParamsProxy.intentKeys[14], z);
        }

        public final void LJIIL(String str) {
            if (str != null) {
                Bundle bundle = this.LIZ;
                SlidesDetailParamsProxy.Companion.getClass();
                bundle.putString(SlidesDetailParamsProxy.intentKeys[5], str);
            }
        }

        public final void LJIILJJIL(int i) {
            Bundle bundle = this.LIZ;
            SlidesDetailParamsProxy.Companion.getClass();
            bundle.putInt(SlidesDetailParamsProxy.intentKeys[20], i);
        }

        public final Builder setOptMuteBGM(Boolean bool) {
            if (bool != null) {
                Bundle bundle = this.LIZ;
                SlidesDetailParamsProxy.Companion.getClass();
                bundle.putBoolean(SlidesDetailParamsProxy.intentKeys[9], bool.booleanValue());
            }
            return this;
        }

        public final void LJ(Bitmap bitmap) {
            StringBuilder sb = StringBuilderCache.get();
            SlidesDetailParamsProxy.Companion.getClass();
            String[] strArr = SlidesDetailParamsProxy.intentKeys;
            sb.append(strArr[30]);
            sb.append('_');
            sb.append(hashCode());
            String strRelease = StringBuilderCache.release(sb);
            if (bitmap != null) {
                InterfaceC1673010tWq.LLLLIILL.getClass();
                ((ConcurrentHashMap) C1672990tWo.LIZ).put(strRelease, bitmap);
                this.LIZ.putString(strArr[30], strRelease);
            }
        }

        public final void LJIILIIL(InterfaceC1067450dm8 interfaceC1067450dm8) {
            StringBuilder sb = StringBuilderCache.get();
            SlidesDetailParamsProxy.Companion.getClass();
            String[] strArr = SlidesDetailParamsProxy.intentKeys;
            sb.append(strArr[12]);
            sb.append('_');
            sb.append(hashCode());
            String strRelease = StringBuilderCache.release(sb);
            InterfaceC1673010tWq.LLLLIILL.getClass();
            ((ConcurrentHashMap) C1672990tWo.LIZ).put(strRelease, interfaceC1067450dm8);
            this.LIZ.putString(strArr[12], strRelease);
        }

        public final Builder setOptExtraBundle(Bundle bundle) {
            StringBuilder sb = StringBuilderCache.get();
            C1678930tgO c1678930tgO = SlidesDetailParamsProxy.Companion;
            c1678930tgO.getClass();
            String[] strArr = SlidesDetailParamsProxy.intentKeys;
            sb.append(strArr[23]);
            sb.append('_');
            sb.append(hashCode());
            String strRelease = StringBuilderCache.release(sb);
            if (bundle != null) {
                InterfaceC1673010tWq.LLLLIILL.getClass();
                ((ConcurrentHashMap) C1672990tWo.LIZ).put(strRelease, bundle);
                Bundle bundle2 = this.LIZ;
                c1678930tgO.getClass();
                bundle2.putString(strArr[23], strRelease);
            }
            return this;
        }
    }

    @Override // X.InterfaceC1678950tgQ
    public void clearSingleton() {
        SlidesDetailParams slidesDetailParams = this.origin;
        C1672990tWo c1672990tWo = InterfaceC1673010tWq.LLLLIILL;
        c1672990tWo.getClass();
        Map<String, Object> map = C1672990tWo.LIZ;
        Bundle originBundle = slidesDetailParams.getOriginBundle();
        String[] strArr = intentKeys;
        ((ConcurrentHashMap) map).remove(originBundle.getString(strArr[10], ""));
        c1672990tWo.getClass();
        ((ConcurrentHashMap) map).remove(slidesDetailParams.getOriginBundle().getString(strArr[11], ""));
        c1672990tWo.getClass();
        ((ConcurrentHashMap) map).remove(slidesDetailParams.getOriginBundle().getString(strArr[12], ""));
        c1672990tWo.getClass();
        ((ConcurrentHashMap) map).remove(slidesDetailParams.getOriginBundle().getString(strArr[23], ""));
        c1672990tWo.getClass();
        ((ConcurrentHashMap) map).remove(slidesDetailParams.getOriginBundle().getString(strArr[30], ""));
        c1672990tWo.getClass();
        ((ConcurrentHashMap) map).remove(slidesDetailParams.getOriginBundle().getString(strArr[34], ""));
    }

    public SlidesDetailParamsProxy(SlidesDetailParams origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }

    @JvmStatic
    public static SlidesDetailParams create(Bundle bundle) {
        Companion.getClass();
        SlidesDetailParams slidesDetailParams = new SlidesDetailParams();
        slidesDetailParams.bindData(bundle);
        return slidesDetailParams;
    }

    @Override // X.InterfaceC1678950tgQ
    public void bindData(Bundle bundle) {
        Bitmap bitmap;
        Bundle bundle2;
        String string;
        String string2;
        String string3;
        InterfaceC1067450dm8 interfaceC1067450dm8;
        Bitmap bitmap2;
        VideoCommentPageParam videoCommentPageParam;
        String string4;
        String string5;
        String string6;
        String string7;
        if (bundle == null) {
            return;
        }
        SlidesDetailParams slidesDetailParams = this.origin;
        slidesDetailParams.setOriginBundle(bundle);
        String[] strArr = intentKeys;
        if (bundle.containsKey(strArr[0]) && (string7 = bundle.getString(strArr[0])) != null) {
            slidesDetailParams.setEventType(string7);
        }
        if (bundle.containsKey(strArr[1]) && (string6 = bundle.getString(strArr[1])) != null) {
            slidesDetailParams.setAwemeId(string6);
        }
        if (bundle.containsKey(strArr[2]) && (string5 = bundle.getString(strArr[2])) != null) {
            slidesDetailParams.setPlayerKey(string5);
        }
        if (bundle.containsKey(strArr[3])) {
            slidesDetailParams.setPosition(bundle.getInt(strArr[3]));
        }
        if (bundle.containsKey(strArr[4])) {
            slidesDetailParams.setImageHeight(bundle.getInt(strArr[4]));
        }
        if (bundle.containsKey(strArr[5]) && (string4 = bundle.getString(strArr[5])) != null) {
            slidesDetailParams.setPreviousPage(string4);
        }
        if (bundle.containsKey(strArr[6])) {
            slidesDetailParams.setPageType(bundle.getInt(strArr[6]));
        }
        if (bundle.containsKey(strArr[7])) {
            slidesDetailParams.setFollowFrom(bundle.getInt(strArr[7]));
        }
        if (bundle.containsKey(strArr[8])) {
            slidesDetailParams.setFollowFromPre(bundle.getInt(strArr[8]));
        }
        if (bundle.containsKey(strArr[9])) {
            slidesDetailParams.setMuteBGM(Boolean.valueOf(CommonUtilsKt.LJIJI(bundle, strArr[9])));
        }
        C0UPX c0upx = null;
        if (bundle.containsKey(strArr[10])) {
            String string8 = bundle.getString(strArr[10], "");
            InterfaceC1673010tWq.LLLLIILL.getClass();
            Object obj = ((ConcurrentHashMap) C1672990tWo.LIZ).get(string8);
            if (obj instanceof VideoCommentPageParam) {
                videoCommentPageParam = (VideoCommentPageParam) obj;
            } else {
                videoCommentPageParam = null;
            }
            slidesDetailParams.setVideoCommentPageParam(videoCommentPageParam);
        }
        if (bundle.containsKey(strArr[11])) {
            String string9 = bundle.getString(strArr[11], "");
            InterfaceC1673010tWq.LLLLIILL.getClass();
            Object obj2 = ((ConcurrentHashMap) C1672990tWo.LIZ).get(string9);
            if (obj2 instanceof Bitmap) {
                bitmap2 = (Bitmap) obj2;
            } else {
                bitmap2 = null;
            }
            slidesDetailParams.setBitmap(bitmap2);
        }
        if (bundle.containsKey(strArr[12])) {
            String string10 = bundle.getString(strArr[12], "");
            InterfaceC1673010tWq.LLLLIILL.getClass();
            Object obj3 = ((ConcurrentHashMap) C1672990tWo.LIZ).get(string10);
            if (obj3 instanceof InterfaceC1067450dm8) {
                interfaceC1067450dm8 = (InterfaceC1067450dm8) obj3;
            } else {
                interfaceC1067450dm8 = null;
            }
            slidesDetailParams.setReferrerTrackNode(interfaceC1067450dm8);
        }
        if (bundle.containsKey(strArr[13]) && (string3 = bundle.getString(strArr[13])) != null) {
            slidesDetailParams.setEnterMethod(string3);
        }
        if (bundle.containsKey(strArr[14])) {
            slidesDetailParams.setPullDownCloseable(bundle.getBoolean(strArr[14]));
        }
        if (bundle.containsKey(strArr[15])) {
            slidesDetailParams.setEnablePhotoAutoPlay(CommonUtilsKt.LJIJI(bundle, strArr[15]));
        }
        if (bundle.containsKey(strArr[16])) {
            slidesDetailParams.setStopByDrag(bundle.getBoolean(strArr[16]));
        }
        if (bundle.containsKey(strArr[17])) {
            slidesDetailParams.setNeedMobVideoPlay(bundle.getBoolean(strArr[17]));
        }
        if (bundle.containsKey(strArr[18])) {
            slidesDetailParams.setNeedMobVideoPlayFinish(bundle.getBoolean(strArr[18]));
        }
        if (bundle.containsKey(strArr[19]) && (string2 = bundle.getString(strArr[19])) != null) {
            slidesDetailParams.setSearchParams(string2);
        }
        if (bundle.containsKey(strArr[20])) {
            slidesDetailParams.setTransitionAnimationType(bundle.getInt(strArr[20]));
        }
        if (bundle.containsKey(strArr[21]) && (string = bundle.getString(strArr[21])) != null) {
            slidesDetailParams.setEnterLocate(string);
        }
        if (bundle.containsKey(strArr[22])) {
            slidesDetailParams.setVideoInitialStartTimeMs(bundle.getInt(strArr[22]));
        }
        if (bundle.containsKey(strArr[23])) {
            String string11 = bundle.getString(strArr[23], "");
            InterfaceC1673010tWq.LLLLIILL.getClass();
            Object obj4 = ((ConcurrentHashMap) C1672990tWo.LIZ).get(string11);
            if (obj4 instanceof Bundle) {
                bundle2 = (Bundle) obj4;
            } else {
                bundle2 = null;
            }
            slidesDetailParams.setExtraBundle(bundle2);
        }
        if (bundle.containsKey(strArr[24])) {
            slidesDetailParams.setMusicPosition(bundle.getInt(strArr[24]));
        }
        if (bundle.containsKey(strArr[26])) {
            slidesDetailParams.setImageWidth(bundle.getInt(strArr[26]));
        }
        if (bundle.containsKey(strArr[27])) {
            slidesDetailParams.setImageLocationInWindow(bundle.getIntArray(strArr[27]));
        }
        if (bundle.containsKey(strArr[28])) {
            slidesDetailParams.setMobExtras(bundle.getBundle(strArr[28]));
        }
        if (bundle.containsKey(strArr[29])) {
            slidesDetailParams.setDisableScaleInEnterAnim(Boolean.valueOf(bundle.getBoolean(strArr[29])));
        }
        if (bundle.containsKey(strArr[30])) {
            String string12 = bundle.getString(strArr[30], "");
            InterfaceC1673010tWq.LLLLIILL.getClass();
            Object obj5 = ((ConcurrentHashMap) C1672990tWo.LIZ).get(string12);
            if (obj5 instanceof Bitmap) {
                bitmap = (Bitmap) obj5;
            } else {
                bitmap = null;
            }
            slidesDetailParams.setCoverBitmap(bitmap);
        }
        if (bundle.containsKey(strArr[31])) {
            slidesDetailParams.setKeepPause(bundle.getBoolean(strArr[31]));
        }
        if (bundle.containsKey(strArr[32])) {
            slidesDetailParams.setChangeMuteBGMWithAutoPlay(bundle.getBoolean(strArr[32]));
        }
        if (bundle.containsKey(strArr[33])) {
            slidesDetailParams.setHashTagFromGroupId(bundle.getString(strArr[33]));
        }
        if (bundle.containsKey(strArr[34])) {
            String string13 = bundle.getString(strArr[34], "");
            InterfaceC1673010tWq.LLLLIILL.getClass();
            Object obj6 = ((ConcurrentHashMap) C1672990tWo.LIZ).get(string13);
            if (obj6 instanceof C0UPX) {
                c0upx = (C0UPX) obj6;
            }
            slidesDetailParams.setPhotosStateDetailConfig(c0upx);
        }
    }

    @Override // X.InterfaceC1678950tgQ
    public void updateToBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        SlidesDetailParams slidesDetailParams = this.origin;
        String eventType = slidesDetailParams.getEventType();
        if (eventType != null) {
            bundle.putString(intentKeys[0], eventType);
        }
        String awemeId = slidesDetailParams.getAwemeId();
        if (awemeId != null) {
            bundle.putString(intentKeys[1], awemeId);
        }
        String playerKey = slidesDetailParams.getPlayerKey();
        if (playerKey != null) {
            bundle.putString(intentKeys[2], playerKey);
        }
        String[] strArr = intentKeys;
        bundle.putInt(strArr[3], slidesDetailParams.getPosition());
        bundle.putInt(strArr[4], slidesDetailParams.getImageHeight());
        String previousPage = slidesDetailParams.getPreviousPage();
        if (previousPage != null) {
            bundle.putString(strArr[5], previousPage);
        }
        bundle.putInt(strArr[6], slidesDetailParams.getPageType());
        bundle.putInt(strArr[7], slidesDetailParams.getFollowFrom());
        bundle.putInt(strArr[8], slidesDetailParams.getFollowFromPre());
        Boolean muteBGM = slidesDetailParams.getMuteBGM();
        if (muteBGM != null) {
            bundle.putBoolean(strArr[9], muteBGM.booleanValue());
        }
        VideoCommentPageParam videoCommentPageParam = slidesDetailParams.getVideoCommentPageParam();
        if (videoCommentPageParam != null) {
            InterfaceC1673010tWq.LLLLIILL.getClass();
            ((ConcurrentHashMap) C1672990tWo.LIZ).put(slidesDetailParams.getOriginBundle().getString(strArr[10], ""), videoCommentPageParam);
        }
        bundle.putString(strArr[10], slidesDetailParams.getOriginBundle().getString(strArr[10], ""));
        Bitmap bitmap = slidesDetailParams.getBitmap();
        if (bitmap != null) {
            InterfaceC1673010tWq.LLLLIILL.getClass();
            ((ConcurrentHashMap) C1672990tWo.LIZ).put(slidesDetailParams.getOriginBundle().getString(strArr[11], ""), bitmap);
        }
        bundle.putString(strArr[11], slidesDetailParams.getOriginBundle().getString(strArr[11], ""));
        InterfaceC1067450dm8 referrerTrackNode = slidesDetailParams.getReferrerTrackNode();
        if (referrerTrackNode != null) {
            InterfaceC1673010tWq.LLLLIILL.getClass();
            ((ConcurrentHashMap) C1672990tWo.LIZ).put(slidesDetailParams.getOriginBundle().getString(strArr[12], ""), referrerTrackNode);
        }
        bundle.putString(strArr[12], slidesDetailParams.getOriginBundle().getString(strArr[12], ""));
        String enterMethod = slidesDetailParams.getEnterMethod();
        if (enterMethod != null) {
            bundle.putString(strArr[13], enterMethod);
        }
        bundle.putBoolean(strArr[14], slidesDetailParams.isPullDownCloseable());
        bundle.putBoolean(strArr[15], slidesDetailParams.getEnablePhotoAutoPlay());
        bundle.putBoolean(strArr[16], slidesDetailParams.getStopByDrag());
        bundle.putBoolean(strArr[17], slidesDetailParams.getNeedMobVideoPlay());
        bundle.putBoolean(strArr[18], slidesDetailParams.getNeedMobVideoPlayFinish());
        String searchParams = slidesDetailParams.getSearchParams();
        if (searchParams != null) {
            bundle.putString(strArr[19], searchParams);
        }
        bundle.putInt(strArr[20], slidesDetailParams.getTransitionAnimationType());
        String enterLocate = slidesDetailParams.getEnterLocate();
        if (enterLocate != null) {
            bundle.putString(strArr[21], enterLocate);
        }
        bundle.putInt(strArr[22], slidesDetailParams.getVideoInitialStartTimeMs());
        Bundle extraBundle = slidesDetailParams.getExtraBundle();
        if (extraBundle != null) {
            InterfaceC1673010tWq.LLLLIILL.getClass();
            ((ConcurrentHashMap) C1672990tWo.LIZ).put(slidesDetailParams.getOriginBundle().getString(strArr[23], ""), extraBundle);
        }
        bundle.putString(strArr[23], slidesDetailParams.getOriginBundle().getString(strArr[23], ""));
        bundle.putInt(strArr[24], slidesDetailParams.getMusicPosition());
        bundle.putInt(strArr[26], slidesDetailParams.getImageWidth());
        bundle.putIntArray(strArr[27], slidesDetailParams.getImageLocationInWindow());
        Bundle mobExtras = slidesDetailParams.getMobExtras();
        if (mobExtras != null) {
            bundle.putBundle(strArr[28], mobExtras);
        }
        Boolean disableScaleInEnterAnim = slidesDetailParams.getDisableScaleInEnterAnim();
        if (disableScaleInEnterAnim != null) {
            bundle.putBoolean(strArr[29], disableScaleInEnterAnim.booleanValue());
        }
        Bitmap coverBitmap = slidesDetailParams.getCoverBitmap();
        if (coverBitmap != null) {
            InterfaceC1673010tWq.LLLLIILL.getClass();
            ((ConcurrentHashMap) C1672990tWo.LIZ).put(slidesDetailParams.getOriginBundle().getString(strArr[30], ""), coverBitmap);
        }
        bundle.putString(strArr[30], slidesDetailParams.getOriginBundle().getString(strArr[30], ""));
        bundle.putBoolean(strArr[31], slidesDetailParams.getKeepPause());
        bundle.putBoolean(strArr[32], slidesDetailParams.getChangeMuteBGMWithAutoPlay());
        FragmentBundleDataDelegateKt.put(bundle, strArr[33], slidesDetailParams.getHashTagFromGroupId());
        C0UPX photosStateDetailConfig = slidesDetailParams.getPhotosStateDetailConfig();
        if (photosStateDetailConfig != null) {
            InterfaceC1673010tWq.LLLLIILL.getClass();
            ((ConcurrentHashMap) C1672990tWo.LIZ).put(slidesDetailParams.getOriginBundle().getString(strArr[34], ""), photosStateDetailConfig);
        }
    }
}
