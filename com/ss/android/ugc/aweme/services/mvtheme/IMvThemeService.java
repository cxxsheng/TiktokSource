package com.ss.android.ugc.aweme.services.mvtheme;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.mvtheme.BirthdayBlessMvParam;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;

/* loaded from: classes5.dex */
public interface IMvThemeService {
    Observable<Effect> downloadEffect(Context context, String str, WeakReference<OnProgressListener> weakReference);

    Observable<Effect> downloadEffectResource(Context context, Effect effect, WeakReference<OnProgressListener> weakReference);

    void gotoSmartVideoAlbum(Activity activity, String str, int i, int i2, String str2, String str3, String str4, String str5, boolean z);

    boolean isEffectReady(Context context, Effect effect);

    boolean isSmartVideo(int i);

    @Deprecated(message = "该接口预期要下线")
    void openBirthdayBlessMvEditPage(OpenEditPageWithMvThemeParam openEditPageWithMvThemeParam, BirthdayBlessMvParam birthdayBlessMvParam);

    @Deprecated(message = "该接口预期要下线")
    void openEditPageWithMvTheme(OpenEditPageWithMvThemeParam openEditPageWithMvThemeParam);

    Dialog provideDefaultLoadingDialog(Activity activity, String str);

    String videoEditDir();

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Observable downloadEffect$default(IMvThemeService iMvThemeService, Context context, String str, WeakReference weakReference, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    weakReference = null;
                }
                return iMvThemeService.downloadEffect(context, str, weakReference);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadEffect");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Observable downloadEffectResource$default(IMvThemeService iMvThemeService, Context context, Effect effect, WeakReference weakReference, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    weakReference = null;
                }
                return iMvThemeService.downloadEffectResource(context, effect, weakReference);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadEffectResource");
        }
    }
}
