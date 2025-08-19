package com.ss.android.ugc.aweme.miniapp.bdp.service.media;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.media.BdpChooseImageCallback;
import com.bytedance.bdp.appbase.media.BdpChooseMediaCallback;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.appbase.media.BdpMediaServiceImpl;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.defaults.image.AlbumMode;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp.bdp.service.media.BdpCustomMediaServiceImpl;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes30.dex */
public class BdpCustomMediaServiceImpl extends BdpMediaServiceImpl {
    public final List<BdpMediaEntity> LIZIZ(List<Bundle> list) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : list) {
            BdpMediaEntity bdpMediaEntity = new BdpMediaEntity(bundle.getString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ""), "", 0L, 0, 0L, 0, "");
            bdpMediaEntity.isOriginal = bundle.getBoolean("is_original");
            arrayList.add(bdpMediaEntity);
        }
        return arrayList;
    }

    @Override // com.bytedance.bdp.appbase.media.BdpMediaServiceImpl, com.bytedance.bdp.appbase.media.BdpMediaService
    public final void startMediaPickActivity(Activity activity, BdpAlbumConfig bdpAlbumConfig, BdpChooseMediaCallback bdpChooseMediaCallback) {
        LIZ(activity, 2, bdpAlbumConfig.getSelectMaxCount(), bdpAlbumConfig.getMaxDuration(), bdpAlbumConfig.getPickMediaType(), bdpAlbumConfig.getMode(), bdpChooseMediaCallback, null);
    }

    @Override // com.bytedance.bdp.appbase.media.BdpMediaServiceImpl, com.bytedance.bdp.appbase.media.BdpMediaService
    public final void chooseImage(final Activity activity, final int i, boolean z, boolean z2, final BdpChooseImageCallback bdpChooseImageCallback) throws Resources.NotFoundException {
        if (z) {
            if (z2) {
                final String string = activity.getResources().getString(R.string.__res_0x7f1160d0);
                final String string2 = activity.getResources().getString(R.string.__res_0x7f114c13);
                final String[] strArr = {string, string2};
                ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showActionSheet(activity, null, strArr, new BdpShowActionSheetCallback() { // from class: X.0wMP
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback
                    public final void onItemClick(int i2) {
                        BdpCustomMediaServiceImpl bdpCustomMediaServiceImpl = this.LIZ;
                        String[] strArr2 = strArr;
                        String str = string;
                        Activity activity2 = activity;
                        BdpChooseImageCallback bdpChooseImageCallback2 = bdpChooseImageCallback;
                        String str2 = string2;
                        int i3 = i;
                        bdpCustomMediaServiceImpl.getClass();
                        if (i2 >= 0 && i2 < 2) {
                            String str3 = strArr2[i2];
                            if (str.equals(str3)) {
                                bdpCustomMediaServiceImpl.LIZ(activity2, 1, 1, 0, 100, AlbumMode.CHOICE_COMPRESS, null, bdpChooseImageCallback2);
                                return;
                            } else {
                                if (!str2.equals(str3)) {
                                    return;
                                }
                                bdpCustomMediaServiceImpl.LIZ(activity2, 2, i3, 0, 100, AlbumMode.CHOICE_COMPRESS, null, bdpChooseImageCallback2);
                                return;
                            }
                        }
                        if (bdpChooseImageCallback2 == null) {
                            return;
                        }
                        bdpChooseImageCallback2.onCancel();
                    }
                });
                return;
            }
        } else if (z2) {
            LIZ(activity, 1, 1, 0, 100, AlbumMode.CHOICE_COMPRESS, null, bdpChooseImageCallback);
            return;
        } else if (!z) {
            return;
        }
        LIZ(activity, 2, i, 0, 100, AlbumMode.CHOICE_COMPRESS, null, bdpChooseImageCallback);
    }

    public final void LIZ(Activity activity, int i, int i2, int i3, int i4, AlbumMode albumMode, final BdpChooseMediaCallback bdpChooseMediaCallback, final BdpChooseImageCallback bdpChooseImageCallback) {
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        Objects.requireNonNull(baseLibDepend);
        Intent chooseMediaIntent = baseLibDepend.getChooseMediaIntent(activity);
        chooseMediaIntent.putExtra("key_choose_num", i2);
        chooseMediaIntent.putExtra("key_choose_max_duration", i3);
        chooseMediaIntent.putExtra("key_choose_media_type", i4);
        chooseMediaIntent.putExtra("album_mode", albumMode.getValue());
        if (i != 1) {
            if (i == 2) {
                chooseMediaIntent.putExtra("key_choose_type", 2);
            }
        } else {
            chooseMediaIntent.putExtra("key_choose_type", 1);
        }
        ActivityUtil.startActivityWithResultCallback(activity, chooseMediaIntent, new BdpActivityResultRequest.Callback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.media.BdpCustomMediaServiceImpl.1
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i5, int i6, Intent intent) {
                ArrayList parcelableArrayListExtra;
                if (intent != null) {
                    parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_media_list");
                } else {
                    parcelableArrayListExtra = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityResult, requestCode = ");
                sb.append(i5);
                sb.append(", resultCode = ");
                sb.append(i6);
                sb.append(", data = ");
                sb.append(intent);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(", mediaList = ");
                sb2.append(parcelableArrayListExtra);
                BdpLogger.d("BdpCustomMediaServiceImpl", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
                BdpChooseMediaCallback bdpChooseMediaCallback2 = bdpChooseMediaCallback;
                if (bdpChooseMediaCallback2 != null) {
                    if (parcelableArrayListExtra != null) {
                        bdpChooseMediaCallback2.onSuccess(BdpCustomMediaServiceImpl.this.LIZIZ(parcelableArrayListExtra));
                        return;
                    } else {
                        bdpChooseMediaCallback2.onFail(3, "data is null");
                        return;
                    }
                }
                BdpChooseImageCallback bdpChooseImageCallback2 = bdpChooseImageCallback;
                if (bdpChooseImageCallback2 == null) {
                    return;
                }
                if (parcelableArrayListExtra != null) {
                    bdpChooseImageCallback2.onSuccess(BdpCustomMediaServiceImpl.this.LIZIZ(parcelableArrayListExtra));
                } else {
                    bdpChooseImageCallback2.onFail("data is null");
                }
            }
        });
    }
}
