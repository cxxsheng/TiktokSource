package com.ss.android.ugc.aweme.services.external;

import java.util.ArrayList;

/* loaded from: classes5.dex */
public interface ICaoService {
    void aggregateAndUploadResult();

    void cleanAllDraft();

    void cleanAllResourceFile();

    void cleanCommon();

    void cleanTempCache();

    String getAllDraftData();

    String getNLEModel();

    void getOfflineTemplateIds(int i);

    String getVENative();

    String getVEPublicAPI();

    void launchAlbum(int i);

    void launchFirstDraft();

    void launchImage();

    void launchImage(int i);

    void launchInfini();

    void launchInfini(ArrayList<String> arrayList);

    void launchVideo();
}
