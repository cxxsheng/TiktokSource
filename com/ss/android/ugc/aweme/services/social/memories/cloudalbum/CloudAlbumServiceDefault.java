package com.ss.android.ugc.aweme.services.social.memories.cloudalbum;

import android.app.Activity;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CloudAlbumServiceDefault implements ICloudAlbumService {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void cancelCreateUploadTask(int i) {
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void chooseMediaForCloudAlbum(Activity activity, EnterFrom enterFrom, Pair<Long, String> pair) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void cleanData() {
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void clear() {
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void ensureAuthorizedToUpload(Context context, String enterFrom, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void getAlbumStatus(long j, Function2<? super String, ? super EcState, Unit> onChanged) {
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public int getEverphotoAuthVersion() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public boolean isUploadPermissionGranted() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void loadImg(Flower flower, String assetId) {
        Intrinsics.checkNotNullParameter(flower, "flower");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void requestUploadPermission(Context context, String enterFrom, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void setEverphotoAuthVersion(int i) {
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void showPermissionDialog(Context context, String enterFrom, ICloudAlbumPermissionCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void showSettingsDialog(Context context, ICloudAlbumSettingsCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void startAlbumDetail(Activity activity, EcAlbumDetailConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void storeJustUploadSucceedIfNeeded() {
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void storeUploadSucceed(int i) {
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void uploadMediasForAlbum(List<? extends EcMediaModel> medias, AlbumFlag albumFlag, String enterFrom, ICloudAlbumUploadCallback callback) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        Intrinsics.checkNotNullParameter(albumFlag, "albumFlag");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public int checkUploadStatus() {
        return CloudAlbumUploadStatus.Never.INSTANCE.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void clearCloudAlbumSetting() {
        ALog.d("Tools-Client.album.ec", "CloudAlbumDefault [clearCloudAlbumSetting]. Actually do nothing");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public Boolean getCloudAlbumSetting() {
        ALog.d("Tools-Client.album.ec", "CloudAlbumDefault [getCloudAlbumSetting], return default null");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public boolean isExperimentOn() {
        ALog.d("Tools-Client.album.ec", "CloudAlbumDefault [isExperimentOn] return default false");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public Object initAlbumSdk(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void putCloudAlbumSetting(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudAlbumDefault [putCloudAlbumSetting] ");
        sb.append(z);
        sb.append(". Actually do nothing");
        ALog.d("Tools-Client.album.ec", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public Boolean getCloudAlbumSetting(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudAlbumDefault [getCloudAlbumSetting] for secUid: ");
        sb.append(secUid);
        sb.append(". return default null");
        ALog.d("Tools-Client.album.ec", StringBuilderCache.release(sb));
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public Object getAlbums(String str, int i, Continuation<? super EcAlbumData> continuation) {
        return new EcAlbumData(null, -1, null);
    }
}
