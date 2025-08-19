package com.ss.android.ugc.aweme.im.share.aweme.only.comment;

import X.AbstractC1069060doj;
import X.C0XDY;
import X.C1064700dhh;
import X.C1065070diI;
import X.C1069070dok;
import X.C1846690y2y;
import X.C1847680y4Z;
import X.C1849180y6z;
import X.C1849200y71;
import X.C509660Js1;
import X.InterfaceC1066480dkZ;
import X.InterfaceC1066490dka;
import X.InterfaceC1739370vFs;
import Y.ACListenerS25S0300000_24;
import Y.ACListenerS37S0200000_24;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareInputEmoticonExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.aweme.only.comment.MultiShareEditPanelModelPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;

/* loaded from: classes18.dex */
public final class MultiShareEditPanelModelPresenter extends QPresenter {
    public DuxButton a;
    public EditText b;
    public DuxButton c;
    public DuxButton d;
    public FrameLayout e;
    public InterfaceC1066480dkZ f;
    public SocialIMViewModel g;
    public boolean h;
    public ViewStub k;
    public ViewStub l;

    /* renamed from: m, reason: collision with root package name */
    public View f10897m;
    public final boolean i = ImShareInputEmoticonExp.LIZ();
    public final InterfaceC1066490dka j = C1846690y2y.LIZIZ.LJIIL();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(524));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(525));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Editable text;
        super.onUnBind();
        EditText editText = this.b;
        if (editText != null && (text = editText.getText()) != null) {
            text.clear();
        }
        this.j.destroy();
        U(this.b);
        InterfaceC1066480dkZ interfaceC1066480dkZ = this.f;
        if (interfaceC1066480dkZ != null) {
            interfaceC1066480dkZ.onDestroy();
        }
    }

    public final void U(View view) {
        if (this.i) {
            InterfaceC1066480dkZ interfaceC1066480dkZ = this.f;
            if (interfaceC1066480dkZ != null) {
                interfaceC1066480dkZ.LIZJ(false);
                return;
            }
            return;
        }
        KeyboardUtils.dismissKeyboard(view);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        DmtEditText dmtEditText;
        AbstractC1069060doj abstractC1069060doj;
        DialogFragment dialogFragment;
        AbstractC1069060doj abstractC1069060doj2;
        DialogFragment dialogFragment2;
        Dialog dialog;
        Bundle extras;
        String string;
        DialogFragment dialogFragment3;
        DialogFragment dialogFragment4;
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<List<IMContact>> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        RemoteImageView remoteImageView;
        Serializable serializable;
        UrlModel urlModel;
        SharePackage sharePackageLIZIZ;
        Bundle extras2;
        String string2;
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        C1069070dok c1069070dok = (C1069070dok) qModel;
        if (!(((LinkedHashMap) c1069070dok.j).get(this) instanceof C1064700dhh)) {
            return;
        }
        SharePackage sharePackageLIZIZ2 = null;
        SocialIMViewModel socialIMViewModel2 = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
        if (socialIMViewModel2 == null) {
            return;
        }
        this.g = socialIMViewModel2;
        this.a = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.send);
        this.b = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.hek);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.fn);
        this.c = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x3n);
        this.d = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x3m);
        DuxButton duxButton = this.c;
        if (duxButton != null) {
            duxButton.setVisibility(8);
        }
        this.k = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bzg);
        this.l = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bze);
        this.f10897m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.hfh);
        EditText editText = this.b;
        String str = "";
        if (editText != null) {
            Resources resources = getQContext().context().getResources();
            if (resources == null || (string2 = resources.getString(R.string.__res_0x7f1144ff)) == null) {
                string2 = "";
            }
            editText.setHint(ImSharePanelTextConfigExp.LIZIZ(string2, ImSharePanelTextConfigExp.LIZ().LJ()));
        }
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJJ(this.b, new ALambdaS855S0100000_24(this, 628));
        InterfaceC1066490dka interfaceC1066490dka = this.j;
        EditText editText2 = this.b;
        if (editText2 instanceof DmtEditText) {
            dmtEditText = (DmtEditText) editText2;
        } else {
            dmtEditText = null;
        }
        interfaceC1066490dka.LIZIZ(dmtEditText);
        if (!((Boolean) this.o.getValue()).booleanValue() && (remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zd_)) != null) {
            remoteImageView.setVisibility(0);
            AbstractC1069060doj abstractC1069060doj3 = c1069070dok.l;
            if (abstractC1069060doj3 != null && (sharePackageLIZIZ = abstractC1069060doj3.LIZIZ()) != null && (extras2 = sharePackageLIZIZ.getExtras()) != null) {
                serializable = extras2.getSerializable("aweme_cover_list");
            } else {
                serializable = null;
            }
            if ((serializable instanceof UrlModel) && (urlModel = (UrlModel) serializable) != null) {
                FrescoHelper.LJIIJJI(urlModel, remoteImageView);
            }
        }
        DuxButton duxButton2 = this.a;
        if (duxButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS37S0200000_24(c1069070dok, this, 52));
        }
        ArrayList arrayList = new ArrayList();
        DuxButton duxButton3 = this.c;
        if (duxButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS37S0200000_24(c1069070dok, this, 51));
        }
        DuxButton duxButton4 = this.d;
        if (duxButton4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton4, new ACListenerS25S0300000_24(this, c1069070dok, arrayList, 24));
        }
        AbstractC1069060doj abstractC1069060doj4 = c1069070dok.l;
        if (abstractC1069060doj4 != null && (dialogFragment3 = abstractC1069060doj4.LIZLLL) != null) {
            SocialIMViewModel socialIMViewModel3 = this.g;
            if (socialIMViewModel3 != null && (mutableLiveData3 = socialIMViewModel3.a) != null) {
                mutableLiveData3.observe(dialogFragment3, new C509660Js1(new ALambdaS908S0100000_24(this, 527)));
            }
            SocialIMViewModel socialIMViewModel4 = this.g;
            if (socialIMViewModel4 != null && (mutableLiveData2 = socialIMViewModel4.n) != null) {
                mutableLiveData2.observe(dialogFragment3, new C509660Js1(new ALambdaS908S0100000_24(this, 528)));
            }
            AbstractC1069060doj abstractC1069060doj5 = c1069070dok.l;
            if (abstractC1069060doj5 != null && (dialogFragment4 = abstractC1069060doj5.LIZLLL) != null && (socialIMViewModel = this.g) != null && (mutableLiveData = socialIMViewModel.e) != null) {
                mutableLiveData.observe(dialogFragment4, new C509660Js1(new ALambdaS908S0100000_24(this, 529)));
            }
        }
        if (this.i && this.f == null) {
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.b7k);
            this.e = frameLayout;
            EditText editText3 = this.b;
            if (editText3 != null) {
                InterfaceC1739370vFs interfaceC1739370vFs = new InterfaceC1739370vFs() { // from class: X.0dkW
                    @Override // X.InterfaceC1739370vFs
                    public final void LIZIZ(int i, boolean z) {
                        MutableLiveData<Boolean> mutableLiveData4;
                        MultiShareEditPanelModelPresenter multiShareEditPanelModelPresenter = this.LIZ;
                        if (z != multiShareEditPanelModelPresenter.h) {
                            multiShareEditPanelModelPresenter.h = z;
                            SocialIMViewModel socialIMViewModel5 = multiShareEditPanelModelPresenter.g;
                            if (socialIMViewModel5 != null && (mutableLiveData4 = socialIMViewModel5.f12338m) != null) {
                                mutableLiveData4.postValue(Boolean.valueOf(z));
                            }
                        }
                    }

                    @Override // X.InterfaceC1739370vFs
                    public final void LIZ(int i, boolean z) {
                        SocialIMViewModel socialIMViewModel5;
                        MutableLiveData<Boolean> mutableLiveData4;
                        int height;
                        ViewGroup.LayoutParams layoutParams;
                        View view = this.LIZ.f10897m;
                        if (view != null && (height = view.getHeight()) > 0) {
                            View view2 = this.LIZ.f10897m;
                            if (view2 != null) {
                                layoutParams = view2.getLayoutParams();
                                if (layoutParams != null) {
                                    if (!z) {
                                        i = -i;
                                    }
                                    layoutParams.height = height + i;
                                }
                            } else {
                                layoutParams = null;
                            }
                            View view3 = this.LIZ.f10897m;
                            if (view3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                            }
                        }
                        MultiShareEditPanelModelPresenter multiShareEditPanelModelPresenter = this.LIZ;
                        if (multiShareEditPanelModelPresenter.h && (socialIMViewModel5 = multiShareEditPanelModelPresenter.g) != null && (mutableLiveData4 = socialIMViewModel5.f12338m) != null) {
                            mutableLiveData4.postValue(Boolean.TRUE);
                        }
                    }
                };
                if (frameLayout != null) {
                    ViewStub viewStub = this.k;
                    ViewStub viewStub2 = this.l;
                    Context context = getQContext().context();
                    C1849200y71 c1849200y71 = new C1849200y71(false, 0, 30);
                    AbstractC1069060doj abstractC1069060doj6 = c1069070dok.l;
                    if (abstractC1069060doj6 != null) {
                        sharePackageLIZIZ2 = abstractC1069060doj6.LIZIZ();
                    }
                    if ((sharePackageLIZIZ2 instanceof CommentSharePackage) && sharePackageLIZIZ2 != null && (extras = sharePackageLIZIZ2.getExtras()) != null && (string = extras.getString("enter_from")) != null) {
                        str = string;
                    }
                    this.f = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LIZLLL(new C1849180y6z(frameLayout, editText3, viewStub, viewStub2, context, interfaceC1739370vFs, 0, c1849200y71, null, str, 1344));
                }
            }
        }
        if (this.i && (abstractC1069060doj2 = c1069070dok.l) != null && (dialogFragment2 = abstractC1069060doj2.LIZLLL) != null && (dialog = dialogFragment2.getDialog()) != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0dkY
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    InterfaceC1066480dkZ interfaceC1066480dkZ;
                    if (i != 4 || keyEvent == null || keyEvent.getAction() != 1 || (interfaceC1066480dkZ = this.a.f) == null || !interfaceC1066480dkZ.LIZ()) {
                        return false;
                    }
                    return true;
                }
            });
        }
        if (!this.i && (abstractC1069060doj = c1069070dok.l) != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null) {
            KeyboardUtils.LIZ(dialogFragment, this.b, new C0XDY() { // from class: X.0dkX
                @Override // X.C0XDY
                public final void onHide() {
                    MutableLiveData<Boolean> mutableLiveData4;
                    MultiShareEditPanelModelPresenter multiShareEditPanelModelPresenter = this.LIZ;
                    if (!multiShareEditPanelModelPresenter.h) {
                        return;
                    }
                    multiShareEditPanelModelPresenter.h = false;
                    SocialIMViewModel socialIMViewModel5 = multiShareEditPanelModelPresenter.g;
                    if (socialIMViewModel5 != null && (mutableLiveData4 = socialIMViewModel5.f12338m) != null) {
                        mutableLiveData4.postValue(Boolean.FALSE);
                    }
                }

                @Override // X.C0XDY
                public final void onShow() {
                    MutableLiveData<Boolean> mutableLiveData4;
                    MultiShareEditPanelModelPresenter multiShareEditPanelModelPresenter = this.LIZ;
                    if (multiShareEditPanelModelPresenter.h) {
                        return;
                    }
                    multiShareEditPanelModelPresenter.h = true;
                    SocialIMViewModel socialIMViewModel5 = multiShareEditPanelModelPresenter.g;
                    if (socialIMViewModel5 != null && (mutableLiveData4 = socialIMViewModel5.f12338m) != null) {
                        mutableLiveData4.postValue(Boolean.TRUE);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void T(X.C1069070dok r4, int r5) {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            X.0doj r0 = r4.l
            r4 = 0
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r1 = r0.LIZIZ()
        Lc:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.comment.CommentSharePackage
            if (r0 == 0) goto L37
            if (r1 == 0) goto L37
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = X.C1064410dhE.LIZIZ(r1)
            if (r3 == 0) goto L38
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r3.getStatistics()
            if (r0 == 0) goto L38
            long r0 = r0.getShareCount()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L26:
            com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent r1 = new com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent
            if (r3 == 0) goto L2e
            java.lang.String r4 = r3.getAid()
        L2e:
            java.lang.String r0 = "feed_panel_share"
            r1.<init>(r0, r4, r5, r2)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
            return
        L37:
            r3 = r4
        L38:
            r2 = r4
            goto L26
        L3a:
            r1 = r4
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.aweme.only.comment.MultiShareEditPanelModelPresenter.T(X.0dok, int):void");
    }

    public final void V(SharePackage sharePackage, String str) {
        String string;
        int size;
        MutableLiveData<List<IMContact>> mutableLiveData;
        List<IMContact> value;
        Bundle extras;
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            string = "";
        }
        SocialIMViewModel socialIMViewModel = this.g;
        if (socialIMViewModel != null && (mutableLiveData = socialIMViewModel.e) != null && (value = mutableLiveData.getValue()) != null) {
            size = value.size();
        } else {
            size = 0;
        }
        c1847680y4Z.LIZLLL(3, string, str, size, null);
    }

    public final void W(SharePackage sharePackage, String str, boolean z) {
        List<IMContact> value;
        MutableLiveData<List<IMContact>> mutableLiveData;
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        SocialIMViewModel socialIMViewModel = this.g;
        if (socialIMViewModel != null && (mutableLiveData = socialIMViewModel.e) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        c1847680y4Z.LIZ(z, 3, sharePackage, str, 105, value);
    }
}
