package com.ss.android.ugc.aweme.dsp.download;

import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.ugc.aweme.utils.StartInstallStatus;

/* loaded from: classes35.dex */
public final class LunaAPKInstallError$HasDoInstallation extends BaseException {
    public static final LunaAPKInstallError$HasDoInstallation INSTANCE = new LunaAPKInstallError$HasDoInstallation();

    public LunaAPKInstallError$HasDoInstallation() {
        super(847802, StartInstallStatus.HAS_DO_INSTALLATION.getValue());
    }
}
