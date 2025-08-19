package com.ss.android.ugc.aweme.memories.utils;

import X.C2268221DjV;
import X.InterfaceC741680SwN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CommonUtilsKt {
    public static final PackComposer LIZIZ() {
        PackComposer packComposer = new PackComposer();
        packComposer.setType(InfiniPackMode.SINGLE_IMAGE);
        packComposer.clip(AFLambdaS375S0000000_18.get$arr$(28));
        return packComposer;
    }

    public static final String LIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        File fileLIZLLL = C2268221DjV.LIZ().LJLL().LJ(creationId).LIZLLL(DraftResourceType.COVER);
        if (!fileLIZLLL.exists()) {
            fileLIZLLL.mkdirs();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLIZLLL);
        sb.append("/composer_cover.jpg");
        return StringBuilderCache.release(sb);
    }

    public static final boolean LIZJ(PackComposer packComposer) {
        Intrinsics.checkNotNullParameter(packComposer, "<this>");
        List<ClipComposer> clips = packComposer.getClips();
        if (!(clips instanceof Collection) || !clips.isEmpty()) {
            for (ClipComposer clipComposer : clips) {
                Intrinsics.checkNotNullParameter(clipComposer, "<this>");
                if (Intrinsics.areEqual(clipComposer.getFileUrl(), "place_holder_aweme")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZLLL(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        List<InfiniClipOriginalData> originDataList = interfaceC741680SwN.getData().getOriginDataList();
        if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
            for (InfiniClipOriginalData infiniClipOriginalData : originDataList) {
                Intrinsics.checkNotNullParameter(infiniClipOriginalData, "<this>");
                if (Intrinsics.areEqual(infiniClipOriginalData.getOriginResourcePath(), "place_holder_aweme")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJ(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        List<InfiniClipOriginalData> originDataList = interfaceC741680SwN.getData().getOriginDataList();
        if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
            for (InfiniClipOriginalData infiniClipOriginalData : originDataList) {
                Intrinsics.checkNotNullParameter(infiniClipOriginalData, "<this>");
                if (Intrinsics.areEqual(infiniClipOriginalData.getOriginResourcePath(), "place_holder_download_image")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJFF(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        List<InfiniClipOriginalData> originDataList = interfaceC741680SwN.getData().getOriginDataList();
        if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
            for (InfiniClipOriginalData infiniClipOriginalData : originDataList) {
                Intrinsics.checkNotNullParameter(infiniClipOriginalData, "<this>");
                if (Intrinsics.areEqual(infiniClipOriginalData.getOriginResourcePath(), "place_holder_download_video")) {
                    return true;
                }
            }
        }
        return false;
    }
}
