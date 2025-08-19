package com.bytedance.ies.xbridge.media.model;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes5.dex */
public final class XDownloadFileMethodParamModel extends XBaseParamModel {
    public static final /* synthetic */ int LJFF = 0;
    public String LIZ;
    public String LIZIZ;
    public XReadableMap LIZJ;
    public XReadableMap LIZLLL;
    public SaveWay LJ;

    public enum SaveWay {
        video,
        image
    }

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "extension", "params", "header", "saveToAlbum"});
    }
}
