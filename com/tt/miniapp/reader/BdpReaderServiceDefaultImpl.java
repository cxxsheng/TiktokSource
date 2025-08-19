package com.tt.miniapp.reader;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.reader.model.NovelDataApiResult;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class BdpReaderServiceDefaultImpl implements IBdpReaderService {
    @Override // com.tt.miniapp.reader.IBdpReaderService
    public void deleteSharedPreferences(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
    }

    @Override // com.tt.miniapp.reader.IBdpReaderService
    public boolean isSupportReader() {
        return false;
    }

    @Override // com.tt.miniapp.reader.IBdpReaderService
    public StatefulNativeComponent createComponent(MiniAppContext appContext) throws Exception {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        throw new Exception("not support");
    }

    @Override // com.tt.miniapp.reader.IBdpReaderService
    public NovelDataApiResult deleteNovelData(BdpAppContext appContext, String cacheType, String bookId, String dataType, String key) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(key, "key");
        return new NovelDataApiResult(1, "not support", null);
    }

    @Override // com.tt.miniapp.reader.IBdpReaderService
    public NovelDataApiResult readNovelData(BdpAppContext appContext, String cacheType, String bookId, String dataType, String key, JSONObject extra) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new NovelDataApiResult(1, "not support", null);
    }

    @Override // com.tt.miniapp.reader.IBdpReaderService
    public NovelDataApiResult writeNovelData(BdpAppContext appContext, String cacheType, String bookId, String dataType, String key, JSONObject data, JSONObject extra) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new NovelDataApiResult(1, "not support", null);
    }
}
