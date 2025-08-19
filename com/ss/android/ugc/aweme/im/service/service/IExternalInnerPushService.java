package com.ss.android.ugc.aweme.im.service.service;

import X.AbstractC2246591Cpi;
import X.C1848030y58;
import X.C815610VsK;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.text.DuxTextView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import io.reactivex.Observable;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public interface IExternalInnerPushService extends IImInnerPushService {
    void LIZ();

    boolean LIZIZ();

    void LIZJ(boolean z);

    @Deprecated(message = "不再新增业务，新增站内push参考https://bytedance.larkoffice.com/docx/AYj6dKVj7ookdoxVbUUcJKVunAc")
    void LIZLLL(String str);

    String LJ();

    void LJFF();

    boolean LJI(String str);

    void LJII();

    void LJIIIIZZ();

    ImageRequest LJIIIZ(String str);

    void LJIIJ();

    void LJIIJJI();

    void LJIIL(FragmentActivity fragmentActivity, C1848030y58 c1848030y58, SocialNotificationContent socialNotificationContent);

    boolean LJIILIIL();

    boolean LJIILJJIL();

    void LJIILL(Bundle bundle, String str, String str2);

    boolean LJIILLIIL();

    void LJIIZILJ(SocialNotificationContent socialNotificationContent, DuxTextView duxTextView, Function1 function1);

    boolean LJIJ();

    boolean LJIJI();

    boolean LJIJJ();

    void LJIJJLI(boolean z);

    void LJIL(int i);

    boolean LJJ();

    @Deprecated(message = "不再新增业务，新增站内push参考https://bytedance.larkoffice.com/docx/AYj6dKVj7ookdoxVbUUcJKVunAc")
    void LJJI(NoticePushMessage noticePushMessage);

    void LJJIFFI();

    boolean LJJII();

    void LJJIII();

    void LJJIIJZLJL(boolean z);

    boolean LJJIIZ(Activity activity, boolean z);

    void LJJIIZI(Context context, String str, String str2, String str3, String str4, String str5, String str6, View view);

    boolean LJJIJ(Activity activity);

    void LJJIJIIJI(IMContact iMContact, Context context, View view, String str, Function0<Unit> function0);

    boolean LJJIJIIJIL();

    @Deprecated(message = "不再新增业务，新增站内push参考https://bytedance.larkoffice.com/docx/AYj6dKVj7ookdoxVbUUcJKVunAc")
    void LJJIJIL(AbstractC2246591Cpi abstractC2246591Cpi);

    void LJJIJL(C815610VsK c815610VsK, String str, String str2, RemindEvent remindEvent);

    void LJJIJLIJ();

    boolean LJJIL();

    void LJJIZ();

    Observable LJJJ();

    String getInnerPushEnterFrom();

    boolean isInnerPushShowing();

    void vibrateOnceWithInnerPush();
}
