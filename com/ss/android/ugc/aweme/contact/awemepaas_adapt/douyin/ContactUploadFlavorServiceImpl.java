package com.ss.android.ugc.aweme.contact.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.contact.awemepaas_adapt.service.IContactUploadFlavorService;

/* loaded from: classes12.dex */
public final class ContactUploadFlavorServiceImpl implements IContactUploadFlavorService {
    public static volatile ContactUploadFlavorServiceImpl LIZ;

    public static ContactUploadFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ContactUploadFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ContactUploadFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.contact.awemepaas_adapt.service.IContactUploadFlavorService
    public final boolean forbidShowContactUpLoadBindDialog() {
        return false;
    }
}
