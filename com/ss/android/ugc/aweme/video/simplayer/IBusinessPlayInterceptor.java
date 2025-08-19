package com.ss.android.ugc.aweme.video.simplayer;

import com.ss.android.ugc.playerkit.model.PrepareData;

/* loaded from: classes36.dex */
public interface IBusinessPlayInterceptor {
    public static final IBusinessPlayInterceptor DEF = new IBusinessPlayInterceptor() { // from class: com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor.1
        @Override // com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor
        public final /* synthetic */ Boolean checkDashEncryptAkInvalid(String str, PrepareData prepareData) {
            return CC.$default$checkDashEncryptAkInvalid(this, str, prepareData);
        }

        @Override // com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor
        public final /* synthetic */ Boolean checkMp4EncryptAkInvalid(String str, PrepareData prepareData) {
            return CC.$default$checkMp4EncryptAkInvalid(this, str, prepareData);
        }

        @Override // com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor
        public final /* synthetic */ Boolean checkPreRenderInvalid(String str, PrepareData prepareData) {
            return CC.$default$checkPreRenderInvalid(this, str, prepareData);
        }

        @Override // com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor
        public final /* synthetic */ long getInitialStartTime(String str) {
            return CC.$default$getInitialStartTime(this, str);
        }
    };

    Boolean checkDashEncryptAkInvalid(String str, PrepareData prepareData);

    Boolean checkMp4EncryptAkInvalid(String str, PrepareData prepareData);

    Boolean checkPreRenderInvalid(String str, PrepareData prepareData);

    long getInitialStartTime(String str);

    /* renamed from: com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static long $default$getInitialStartTime(IBusinessPlayInterceptor iBusinessPlayInterceptor, String str) {
            return -1L;
        }

        public static Boolean $default$checkDashEncryptAkInvalid(IBusinessPlayInterceptor iBusinessPlayInterceptor, String str, PrepareData prepareData) {
            return Boolean.FALSE;
        }

        public static Boolean $default$checkMp4EncryptAkInvalid(IBusinessPlayInterceptor iBusinessPlayInterceptor, String str, PrepareData prepareData) {
            return Boolean.FALSE;
        }

        public static Boolean $default$checkPreRenderInvalid(IBusinessPlayInterceptor iBusinessPlayInterceptor, String str, PrepareData prepareData) {
            return Boolean.FALSE;
        }
    }
}
