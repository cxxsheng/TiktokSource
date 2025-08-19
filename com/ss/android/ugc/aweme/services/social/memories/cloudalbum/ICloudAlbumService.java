package com.ss.android.ugc.aweme.services.social.memories.cloudalbum;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.CloudAlbumUploadStatus;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumData;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumDetailConfig;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcMediaModel;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcState;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EnterFrom;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public interface ICloudAlbumService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void cancelCreateUploadTask(int i);

    int checkUploadStatus();

    void chooseMediaForCloudAlbum(Activity activity, EnterFrom enterFrom, Pair<Long, String> pair);

    void cleanData();

    void clear();

    void clearCloudAlbumSetting();

    void ensureAuthorizedToUpload(Context context, String str, Function1<? super Boolean, Unit> function1);

    void getAlbumStatus(long j, Function2<? super String, ? super EcState, Unit> function2);

    Object getAlbums(String str, int i, Continuation<? super EcAlbumData> continuation);

    Boolean getCloudAlbumSetting();

    Boolean getCloudAlbumSetting(String str);

    int getEverphotoAuthVersion();

    Object initAlbumSdk(Continuation<? super Unit> continuation);

    boolean isExperimentOn();

    boolean isUploadPermissionGranted();

    void loadImg(Flower flower, String str);

    void putCloudAlbumSetting(boolean z);

    void requestUploadPermission(Context context, String str, Function1<? super Boolean, Unit> function1);

    void setEverphotoAuthVersion(int i);

    void showPermissionDialog(Context context, String str, ICloudAlbumPermissionCallback iCloudAlbumPermissionCallback);

    void showSettingsDialog(Context context, ICloudAlbumSettingsCallback iCloudAlbumSettingsCallback);

    void startAlbumDetail(Activity activity, EcAlbumDetailConfig ecAlbumDetailConfig);

    void storeJustUploadSucceedIfNeeded();

    void storeUploadSucceed(int i);

    void uploadMediasForAlbum(List<? extends EcMediaModel> list, AlbumFlag albumFlag, String str, ICloudAlbumUploadCallback iCloudAlbumUploadCallback);

    public static final class DefaultImpls {
        public static int checkUploadStatus(ICloudAlbumService iCloudAlbumService) {
            return CloudAlbumUploadStatus.Never.INSTANCE.getValue();
        }
    }
}
