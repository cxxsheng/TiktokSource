package com.ss.android.ugc.aweme.utils;

import X.C2264311DdC;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.AVUploadMiscInfoTypeAdapterFactory;
import com.ss.android.ugc.aweme.follow.service.FollowFeedServiceImpl;
import com.ss.android.ugc.aweme.net.BaseResponseObjectTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.CollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.ModelCheckerTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.MusicTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.PatchArrayTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.PatchCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.PatchMapTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.UserTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.ab.PatchMapAB;
import com.ss.android.ugc.aweme.net.ab.StreamPatch2Opt;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.shortvideo.ab.AVUploadMiscStructOptAB;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.typeadapter.BackgroundVideoDeserializer;
import com.tananaev.jsonpatch.JsonPath;
import com.tananaev.jsonpatch.gson.AbsOperationDeserializer;
import com.tananaev.jsonpatch.gson.JsonPathDeserializer;
import com.tananaev.jsonpatch.operation.AbsOperation;

/* loaded from: classes21.dex */
public class GsonHolder implements GsonProvider {
    public static volatile GsonHolder LIZIZ;
    public final Gson LIZ;

    public static GsonHolder LIZJ() {
        if (LIZIZ == null) {
            synchronized (GsonHolder.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GsonHolder();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.utils.GsonProvider
    public final Gson getGson() {
        return this.LIZ;
    }

    public static GsonProvider LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(GsonProvider.class, false);
        if (serviceFromMap != null) {
            return (GsonProvider) serviceFromMap;
        }
        return LIZJ();
    }

    public GsonHolder() {
        GsonBuilder gsonBuilderLIZ = LIZ();
        gsonBuilderLIZ.registerTypeAdapterFactory(BusinessTypeAdapterFactoryDelegate.INSTANCE);
        FollowFeedServiceImpl.LJ().LIZJ(gsonBuilderLIZ);
        FamiliarTabService.INSTANCE.cachePreloadService().LIZJ(gsonBuilderLIZ);
        this.LIZ = gsonBuilderLIZ.create();
    }

    public static GsonBuilder LIZ() {
        GsonBuilder gsonBuilderCreateAdapterGsonBuilder = JsonParseUtils.createAdapterGsonBuilder();
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapter(JsonPath.class, new JsonPathDeserializer());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapter(AbsOperation.class, new AbsOperationDeserializer());
        if (((Boolean) StreamPatch2Opt.LIZ.getValue()).booleanValue()) {
            gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new PatchArrayTypeAdapterFactory());
            gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new PatchCollectionTypeAdapterFactory());
        }
        if (((Boolean) PatchMapAB.LIZ.getValue()).booleanValue()) {
            gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new PatchMapTypeAdapterFactory());
        }
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new ModelCheckerTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new CollectionTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new MusicTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new UserTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapter(BackgroundVideo.class, new BackgroundVideoDeserializer());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new BaseResponseObjectTypeAdapterFactory());
        if (((Boolean) AVUploadMiscStructOptAB.LIZ.getValue()).booleanValue()) {
            gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new AVUploadMiscInfoTypeAdapterFactory());
        }
        C2264311DdC.LIZIZ.LIZLLL(gsonBuilderCreateAdapterGsonBuilder);
        return gsonBuilderCreateAdapterGsonBuilder;
    }
}
