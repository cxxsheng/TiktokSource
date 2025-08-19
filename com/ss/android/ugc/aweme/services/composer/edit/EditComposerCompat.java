package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.services.composer.IComposerSessionService;
import com.ss.android.ugc.aweme.services.social.composer.ComposerFrom;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import com.ss.ugc.aweme.EditComposerModel;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "使用 EditorComposerCompat", replaceWith = @ReplaceWith(expression = "EditorComposerCompat", imports = {}))
/* loaded from: classes5.dex */
public class EditComposerCompat extends EditComposerModel {
    public static final Parcelable.Creator<EditComposerCompat> CREATOR = new Creator();
    public ComposerFrom from;

    public static final class Creator implements Parcelable.Creator<EditComposerCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditComposerCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditComposerCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditComposerCompat[] newArray(int i) {
            return new EditComposerCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.EditComposerModel, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final ComposerFrom getFrom() {
        return this.from;
    }

    public EditComposerCompat() {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final EditUiConfig getUiConfig() {
        IComposerSessionService iComposerSessionService = (IComposerSessionService) ServiceManagerExt.getOrNull(IComposerSessionService.class);
        String creationId = null;
        if (iComposerSessionService == null) {
            return null;
        }
        EditComposerBasicInfo basicInfo = getBasicInfo();
        if (basicInfo != null) {
            creationId = basicInfo.getCreationId();
        }
        return iComposerSessionService.getUiConfigDelegatedBySessionReference(creationId);
    }

    public final void setFrom(ComposerFrom composerFrom) {
        this.from = composerFrom;
    }

    public final void setUiConfig(EditUiConfig editUiConfig) {
        String creationId;
        if (editUiConfig == null) {
            IComposerSessionService iComposerSessionService = (IComposerSessionService) ServiceManagerExt.getOrNull(IComposerSessionService.class);
            if (iComposerSessionService != null) {
                iComposerSessionService.restoreUiConfigAsSessionReference(new EditUiConfig());
                return;
            }
            return;
        }
        EditComposerBasicInfo basicInfo = getBasicInfo();
        if (basicInfo != null) {
            creationId = basicInfo.getCreationId();
        } else {
            creationId = null;
        }
        editUiConfig.setSessionId(creationId);
        IComposerSessionService iComposerSessionService2 = (IComposerSessionService) ServiceManagerExt.getOrNull(IComposerSessionService.class);
        if (iComposerSessionService2 != null) {
            iComposerSessionService2.restoreUiConfigAsSessionReference(editUiConfig);
        }
    }
}
