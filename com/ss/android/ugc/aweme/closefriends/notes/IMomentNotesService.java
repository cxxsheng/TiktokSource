package com.ss.android.ugc.aweme.closefriends.notes;

import X.C1406970mbk;
import X.C1407000mbn;
import X.C1674520tZH;
import X.C20693215rT;
import X.C958870ax0;
import X.InterfaceC1406930mbg;
import X.InterfaceC1853080yDH;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import java.util.List;
import java.util.Map;

/* loaded from: classes24.dex */
public interface IMomentNotesService {
    void Ac(Map<String, NotesInfo> map);

    void Bc(C1406970mbk c1406970mbk);

    void Cc();

    void Dc(C1674520tZH c1674520tZH);

    void Ec(Boolean bool, String str);

    InterfaceC1406930mbg Fc(ViewStub viewStub, Context context);

    boolean Gc(View view);

    void Hc(IMContact iMContact);

    boolean Ic(String str, String str2);

    void Jc(String str);

    boolean Kc();

    String LIZ(Aweme aweme);

    boolean LJI();

    void LJIIL(List<C958870ax0> list);

    void Lc(IMomentPublishModel iMomentPublishModel);

    void Mc(Aweme aweme);

    C1407000mbn Nc(String str);

    void Oc(C1406970mbk c1406970mbk);

    String Pc(long j, Context context);

    void Qc(Aweme aweme);

    void Rc(Aweme aweme);

    void Sc(Activity activity, IMomentPublishModel iMomentPublishModel);

    Map<String, NotesInfo> wc();

    void xc(String str, String str2, boolean z);

    void yc(C20693215rT c20693215rT);

    InterfaceC1853080yDH zc(ViewStub viewStub, Context context);
}
