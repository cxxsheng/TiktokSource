package com.ss.android.ugc.aweme.commercialize.feed.photo.model;

import X.C1672960tWl;
import X.C1672990tWo;
import X.C1678920tgN;
import X.InterfaceC1332450kfY;
import X.InterfaceC1673010tWq;
import X.InterfaceC1678950tgQ;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.ss.android.ugc.aweme.commercialize.feed.photo.model.AdPhotoDetailParams;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdPhotoDetailParamsProxy implements InterfaceC1678950tgQ {
    public static final C1678920tgN Companion = new InterfaceC1332450kfY<AdPhotoDetailParams>() { // from class: X.0tgN
        @Override // X.InterfaceC1332450kfY
        public final AdPhotoDetailParams LIZ(Bundle bundle) {
            AdPhotoDetailParams adPhotoDetailParams = new AdPhotoDetailParams();
            adPhotoDetailParams.bindData(bundle);
            return adPhotoDetailParams;
        }
    };
    public static final String[] intentKeys = {"page_data_prefix_aweme_id", "page_data_prefix_status_bar_height", "page_data_prefix_bottom_tab_height", "page_data_prefix_long_desc_expanded", "page_data_prefix_bitmap", "page_data_prefix_event_type", "page_data_prefix_page_type", "page_data_prefix_enter_method", "page_data_prefix_auto_play_slides", "page_data_prefix_slides_position", "page_data_prefix_player_key", "page_data_prefix_auto_play_music"};
    public final AdPhotoDetailParams origin;

    @JvmStatic
    public static final C1672960tWl builder() {
        Companion.getClass();
        return new C1672960tWl();
    }

    @Override // X.InterfaceC1678950tgQ
    public void update() {
        updateToBundle(this.origin.getOriginBundle());
    }

    @Override // X.InterfaceC1678950tgQ
    public void clearSingleton() {
        AdPhotoDetailParams adPhotoDetailParams = this.origin;
        InterfaceC1673010tWq.LLLLIILL.getClass();
        ((ConcurrentHashMap) C1672990tWo.LIZ).remove(adPhotoDetailParams.getOriginBundle().getString(intentKeys[4], ""));
    }

    public AdPhotoDetailParamsProxy(AdPhotoDetailParams origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }

    @JvmStatic
    public static AdPhotoDetailParams create(Bundle bundle) {
        Companion.getClass();
        AdPhotoDetailParams adPhotoDetailParams = new AdPhotoDetailParams();
        adPhotoDetailParams.bindData(bundle);
        return adPhotoDetailParams;
    }

    @Override // X.InterfaceC1678950tgQ
    public void updateToBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        AdPhotoDetailParams adPhotoDetailParams = this.origin;
        String awemeId = adPhotoDetailParams.getAwemeId();
        if (awemeId != null) {
            bundle.putString(intentKeys[0], awemeId);
        }
        String[] strArr = intentKeys;
        bundle.putInt(strArr[1], adPhotoDetailParams.getStatusBarHeight());
        bundle.putInt(strArr[2], adPhotoDetailParams.getBottomTabHeight());
        bundle.putBoolean(strArr[3], adPhotoDetailParams.getLongDescExpanded());
        Bitmap bitmap = adPhotoDetailParams.getBitmap();
        if (bitmap != null) {
            InterfaceC1673010tWq.LLLLIILL.getClass();
            ((ConcurrentHashMap) C1672990tWo.LIZ).put(adPhotoDetailParams.getOriginBundle().getString(strArr[4], ""), bitmap);
        }
        bundle.putString(strArr[4], adPhotoDetailParams.getOriginBundle().getString(strArr[4], ""));
        String eventType = adPhotoDetailParams.getEventType();
        if (eventType != null) {
            bundle.putString(strArr[5], eventType);
        }
        Integer pageType = adPhotoDetailParams.getPageType();
        if (pageType != null) {
            bundle.putInt(strArr[6], pageType.intValue());
        }
        String enterMethod = adPhotoDetailParams.getEnterMethod();
        if (enterMethod != null) {
            bundle.putString(strArr[7], enterMethod);
        }
        bundle.putBoolean(strArr[8], adPhotoDetailParams.getAutoPlaySlides());
        bundle.putInt(strArr[9], adPhotoDetailParams.getSlidesPosition());
        String playerKey = adPhotoDetailParams.getPlayerKey();
        if (playerKey != null) {
            bundle.putString(strArr[10], playerKey);
        }
        bundle.putBoolean(strArr[11], adPhotoDetailParams.getAutoPlayMusic());
    }

    @Override // X.InterfaceC1678950tgQ
    public void bindData(Bundle bundle) {
        Bitmap bitmap;
        if (bundle == null) {
            return;
        }
        AdPhotoDetailParams adPhotoDetailParams = this.origin;
        adPhotoDetailParams.setOriginBundle(bundle);
        String[] strArr = intentKeys;
        if (bundle.containsKey(strArr[0]) && bundle.getString(strArr[0]) != null) {
            adPhotoDetailParams.setAwemeId(bundle.getString(strArr[0]));
        }
        if (bundle.containsKey(strArr[1])) {
            adPhotoDetailParams.setStatusBarHeight(bundle.getInt(strArr[1]));
        }
        if (bundle.containsKey(strArr[2])) {
            adPhotoDetailParams.setBottomTabHeight(bundle.getInt(strArr[2]));
        }
        if (bundle.containsKey(strArr[3])) {
            adPhotoDetailParams.setLongDescExpanded(bundle.getBoolean(strArr[3]));
        }
        if (bundle.containsKey(strArr[4])) {
            String string = bundle.getString(strArr[4], "");
            InterfaceC1673010tWq.LLLLIILL.getClass();
            Object obj = ((ConcurrentHashMap) C1672990tWo.LIZ).get(string);
            if (obj instanceof Bitmap) {
                bitmap = (Bitmap) obj;
            } else {
                bitmap = null;
            }
            adPhotoDetailParams.setBitmap(bitmap);
        }
        if (bundle.containsKey(strArr[5]) && bundle.getString(strArr[5]) != null) {
            adPhotoDetailParams.setEventType(bundle.getString(strArr[5]));
        }
        if (bundle.containsKey(strArr[6])) {
            adPhotoDetailParams.setPageType(Integer.valueOf(bundle.getInt(strArr[6])));
        }
        if (bundle.containsKey(strArr[7]) && bundle.getString(strArr[7]) != null) {
            adPhotoDetailParams.setEnterMethod(bundle.getString(strArr[7]));
        }
        if (bundle.containsKey(strArr[8])) {
            adPhotoDetailParams.setAutoPlaySlides(bundle.getBoolean(strArr[8]));
        }
        if (bundle.containsKey(strArr[9])) {
            adPhotoDetailParams.setSlidesPosition(bundle.getInt(strArr[9]));
        }
        if (bundle.containsKey(strArr[10]) && bundle.getString(strArr[10]) != null) {
            adPhotoDetailParams.setPlayerKey(bundle.getString(strArr[10]));
        }
        if (bundle.containsKey(strArr[11])) {
            adPhotoDetailParams.setAutoPlayMusic(bundle.getBoolean(strArr[11]));
        }
    }

    @JvmStatic
    public static final void penetrateParams(Bundle bundle, Bundle newBundle) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(newBundle, "newBundle");
        if (bundle != null) {
            String[] strArr = intentKeys;
            if (bundle.containsKey(strArr[0])) {
                String str = strArr[0];
                newBundle.putString(str, bundle.getString(str));
            }
            if (bundle.containsKey(strArr[1])) {
                String str2 = strArr[1];
                newBundle.putInt(str2, bundle.getInt(str2));
            }
            if (bundle.containsKey(strArr[2])) {
                String str3 = strArr[2];
                newBundle.putInt(str3, bundle.getInt(str3));
            }
            if (bundle.containsKey(strArr[3])) {
                String str4 = strArr[3];
                newBundle.putBoolean(str4, bundle.getBoolean(str4));
            }
            if (bundle.containsKey(strArr[4])) {
                String str5 = strArr[4];
                newBundle.putString(str5, bundle.getString(str5));
            }
            if (bundle.containsKey(strArr[5])) {
                String str6 = strArr[5];
                newBundle.putString(str6, bundle.getString(str6));
            }
            if (bundle.containsKey(strArr[6])) {
                String str7 = strArr[6];
                newBundle.putInt(str7, bundle.getInt(str7));
            }
            if (bundle.containsKey(strArr[7])) {
                String str8 = strArr[7];
                newBundle.putString(str8, bundle.getString(str8));
            }
            if (bundle.containsKey(strArr[8])) {
                String str9 = strArr[8];
                newBundle.putBoolean(str9, bundle.getBoolean(str9));
            }
            if (bundle.containsKey(strArr[9])) {
                String str10 = strArr[9];
                newBundle.putInt(str10, bundle.getInt(str10));
            }
            if (bundle.containsKey(strArr[10])) {
                String str11 = strArr[10];
                newBundle.putString(str11, bundle.getString(str11));
            }
            if (bundle.containsKey(strArr[11])) {
                String str12 = strArr[11];
                newBundle.putBoolean(str12, bundle.getBoolean(str12));
            }
        }
    }
}
