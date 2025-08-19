package com.ss.android.ugc.aweme.tools.imagetemplate.davinci;

import X.C0U9C;
import X.C1I7Z;
import X.C20786516Fo;
import X.C2268221DjV;
import android.app.Application;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResDirManager;
import com.ss.ugc.android.davinciresource.BuildInModelFinder;
import com.ss.ugc.android.davinciresource.RequirementsPeeker;
import com.ss.ugc.android.davinciresource.jni.AlgorithmResourceGlobalSettings;
import com.ss.ugc.android.davinciresource.jni.AlgorithmResourceHandler;
import com.ss.ugc.android.davinciresource.jni.ArtistResourceHandler;
import com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback;
import com.ss.ugc.android.davinciresource.jni.DAVCreator;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback;
import com.ss.ugc.android.davinciresource.jni.DAVResourceManager;
import com.ss.ugc.android.davinciresource.jni.LokiResourceHandler;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.MediaResourceConfig;
import com.ss.ugc.android.davinciresource.jni.MediaResourceHandler;
import com.ss.ugc.android.davinciresource.jni.UrlResourceHandler;
import com.ss.ugc.android.davinciresource.jni.ZipResourceHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes50.dex */
public final class DavinciDownloader {
    public static final /* synthetic */ int LJI = 0;
    public final DAVResourceManager LIZ;
    public final C1I7Z LIZIZ;
    public final List<DAVResourceFetchCallback> LIZJ;
    public final List<DAVBatchResourceFetchCallback> LIZLLL;
    public BuildInModelFinder LJ;
    public RequirementsPeeker LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes49.dex */
    public static final class DAVType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DAVType[] $VALUES;
        public static final DAVType ARTIST;
        public static final DAVType LOKI;
        public static final DAVType MEDIA;
        public static final DAVType URL;
        public static final DAVType URS;
        public static final DAVType VECLOUD;
        public static final DAVType ZIP;

        public static EnumEntries<DAVType> getEntries() {
            return $ENTRIES;
        }

        public static DAVType[] values() {
            return (DAVType[]) $VALUES.clone();
        }

        static {
            DAVType dAVType = new DAVType("LOKI", 0);
            LOKI = dAVType;
            DAVType dAVType2 = new DAVType("VECLOUD", 1);
            VECLOUD = dAVType2;
            DAVType dAVType3 = new DAVType("MEDIA", 2);
            MEDIA = dAVType3;
            DAVType dAVType4 = new DAVType("ARTIST", 3);
            ARTIST = dAVType4;
            DAVType dAVType5 = new DAVType("URL", 4);
            URL = dAVType5;
            DAVType dAVType6 = new DAVType("ZIP", 5);
            ZIP = dAVType6;
            DAVType dAVType7 = new DAVType("URS", 6);
            URS = dAVType7;
            DAVType[] dAVTypeArr = {dAVType, dAVType2, dAVType3, dAVType4, dAVType5, dAVType6, dAVType7};
            $VALUES = dAVTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dAVTypeArr);
        }

        public static DAVType valueOf(String str) {
            return (DAVType) Enum.valueOf(DAVType.class, str);
        }

        public DAVType(String str, int i) {
        }
    }

    public DavinciDownloader() {
        String str;
        DAVResourceManager dAVResourceManagerCreateDefaultResourceManager = DAVCreator.createDefaultResourceManager();
        this.LIZ = dAVResourceManagerCreateDefaultResourceManager;
        this.LIZIZ = new C1I7Z();
        this.LIZJ = Collections.synchronizedList(new ArrayList());
        this.LIZLLL = Collections.synchronizedList(new ArrayList());
        dAVResourceManagerCreateDefaultResourceManager.registerResourceHandler(UrlResourceHandler.create());
        dAVResourceManagerCreateDefaultResourceManager.registerResourceHandler(ZipResourceHandler.create());
        String strLIZJ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZJ();
        boolean z = C0U9C.LIZ;
        strLIZJ = strLIZJ == null ? "online" : strLIZJ;
        LokiResourceHandler.Builder builderAppVersion = new LokiResourceHandler.Builder().accessKey("2175d8b0ec9e11e9a93f757b638ad4d7").appID(String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ())).channel(strLIZJ).sdkVersion(TEEffectUtils.getEffectVersion()).appVersion(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ());
        String str2 = Build.MODEL;
        LokiResourceHandler.Builder builderPlatform = builderAppVersion.deviceType(str2).effectCacheDir(ResDirManager.LIZIZ()).platform("android");
        C2268221DjV.LIZ().getApplicationService().getClass();
        dAVResourceManagerCreateDefaultResourceManager.registerResourceHandler(builderPlatform.deviceId(TeaAgent.getServerDeviceId()).host("https://effect.snssdk.com").build());
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        BuildInModelFinder buildInModelFinder = new BuildInModelFinder(applicationLIZIZ);
        this.LJ = buildInModelFinder;
        AlgorithmResourceGlobalSettings.setBuildInModelFinder(buildInModelFinder);
        RequirementsPeeker requirementsPeeker = new RequirementsPeeker();
        this.LJFF = requirementsPeeker;
        AlgorithmResourceGlobalSettings.setRequirementsPeeker(requirementsPeeker);
        AlgorithmResourceHandler.Builder builderPlatform2 = new AlgorithmResourceHandler.Builder().accessKey("0051d530508b11e9b441ed975323ebf8").appID(String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ())).sdkVersion(TEEffectUtils.getEffectVersion()).appVersion(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ()).deviceType(str2).cacheDir(ResDirManager.LIZLLL()).platform("android");
        C2268221DjV.LIZ().getApplicationService().getClass();
        dAVResourceManagerCreateDefaultResourceManager.registerResourceHandler(builderPlatform2.deviceId(TeaAgent.getServerDeviceId()).host("https://aweme.snssdk.com").build());
        MediaResourceConfig mediaResourceConfig = new MediaResourceConfig();
        if (C2268221DjV.LIZ().LJLI().isBOEEnable()) {
            str = "https://media-assets-boe.bytedance.net";
        } else {
            str = "https://media.amemv.com";
        }
        mediaResourceConfig.setHost(str);
        C2268221DjV.LIZ().getApplicationService().getClass();
        mediaResourceConfig.setDeviceId(TeaAgent.getServerDeviceId());
        mediaResourceConfig.setAutoUnzip(true);
        mediaResourceConfig.setDefaultCacheDir(ResDirManager.LIZJ());
        dAVResourceManagerCreateDefaultResourceManager.registerResourceHandler(MediaResourceHandler.create(mediaResourceConfig));
        ArtistResourceHandler.Builder builderDeviceType = new ArtistResourceHandler.Builder().host("https://sdk-api.heycan.com").appID(String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ())).artistSDKVersion(TEEffectUtils.getEffectVersion()).versionCode("XX.Y.Z").appVersion(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ()).deviceType(str2);
        C2268221DjV.LIZ().getApplicationService().getClass();
        dAVResourceManagerCreateDefaultResourceManager.registerResourceHandler(builderDeviceType.deviceId(TeaAgent.getServerDeviceId()).channel(strLIZJ).devicePlatform("android").region("cn").cacheDir(ResDirManager.LIZ()).build());
    }

    public final boolean LIZ(DAVResource resource) {
        DAVResource dAVResourceFetchResourceFromCache;
        Intrinsics.checkNotNullParameter(resource, "resource");
        ResDirManager.LJFF();
        C1I7Z c1i7z = this.LIZIZ;
        String resourceId = resource.getResourceId();
        if (resourceId != null) {
            if (c1i7z.LIZ.get(resourceId) != null && (dAVResourceFetchResourceFromCache = this.LIZ.fetchResourceFromCache(resource.getResourceId())) != null && dAVResourceFetchResourceFromCache.getResourceFile() != null) {
                return true;
            }
            return false;
        }
        c1i7z.getClass();
        return false;
    }

    public final void LIZIZ(final DAVResource resource, MapStringString extraParams, final DAVResourceFetchCallback callback) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ResDirManager.LJFF();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        DAVResourceFetchCallback dAVResourceFetchCallback = new DAVResourceFetchCallback() { // from class: X.1IGc
            @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
            public final void onProgress(int i) {
                callback.onProgress(i);
            }

            @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
            public final void onError(int i) {
                this.LIZ.LIZJ.remove(this);
                C1I7Z c1i7z = this.LIZ.LIZIZ;
                String resourceId = resource.getResourceId();
                if (resourceId != null) {
                    c1i7z.LIZ.remove(resourceId);
                } else {
                    c1i7z.getClass();
                }
                callback.onError(i);
            }

            @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
            public final void onSuccess(DAVResource dAVResource) {
                this.LIZ.LIZJ.remove(this);
                C1I7Z c1i7z = this.LIZ.LIZIZ;
                String resourceId = resource.getResourceId();
                if (resourceId != null) {
                    c1i7z.LIZ.put(resourceId, c1i7z.LIZIZ);
                } else {
                    c1i7z.getClass();
                }
                if (!booleanRef.element) {
                    ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[DavinciDownloader:fetchResource] cost ");
                    sb.append(System.currentTimeMillis() - longRef.element);
                    String strRelease = StringBuilderCache.release(sb);
                    imageTemplateUtils.getClass();
                    ImageTemplateUtils.LJI(strRelease);
                }
                callback.onSuccess(dAVResource);
            }
        };
        this.LIZJ.add(dAVResourceFetchCallback);
        longRef.element = System.currentTimeMillis();
        C1I7Z c1i7z = this.LIZIZ;
        String resourceId = resource.getResourceId();
        if (resourceId != null) {
            if (c1i7z.LIZ.get(resourceId) != null) {
                DAVResource dAVResourceFetchResourceFromCache = this.LIZ.fetchResourceFromCache(resource.getResourceId());
                if (dAVResourceFetchResourceFromCache != null && dAVResourceFetchResourceFromCache.getResourceFile() != null) {
                    booleanRef.element = true;
                    ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[DavinciDownloader:fetchResourceFromCache] cost ");
                    sb.append(System.currentTimeMillis() - longRef.element);
                    String strRelease = StringBuilderCache.release(sb);
                    imageTemplateUtils.getClass();
                    ImageTemplateUtils.LJI(strRelease);
                    dAVResourceFetchCallback.onProgress(100);
                    dAVResourceFetchCallback.onSuccess(dAVResourceFetchResourceFromCache);
                    return;
                }
                this.LIZ.fetchResource(resource, extraParams, dAVResourceFetchCallback);
                return;
            }
        } else {
            c1i7z.getClass();
        }
        this.LIZ.fetchResource(resource, extraParams, dAVResourceFetchCallback);
    }
}
