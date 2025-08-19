package com.ss.android.ugc.aweme.comment.ui;

import X.C1317804yz;
import X.C1317904z0;
import X.InterfaceC1294504vE;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS658S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.comment.model.FastCommentAddResponse;
import com.ss.android.ugc.aweme.comment.model.FastCommentText;
import com.ss.android.ugc.aweme.comment.model.FastComments;
import com.ss.android.ugc.aweme.comment.ui.KeyboardFastCommentAddDialog;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class KeyboardFastCommentAddDialog extends AppCompatDialog {
    public DmtButton btnCancel;
    public DmtButton btnConfirm;
    public final InterfaceC1294504vE callback;
    public final User curUser;
    public Disposable disposable;
    public final String enterFrom;
    public final String enterMethod;
    public EditText etInput;
    public int maxWords;
    public TextView tvMaxHint;
    public View view;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        KeyboardUtils.dismissKeyboard(this.etInput);
        super.cancel();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        KeyboardUtils.dismissKeyboard(this.etInput);
        super.dismiss();
    }

    public final void sendAddFastCommentRequest(final String str) {
        if (str.length() == 0) {
            DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f1115f5).show();
            return;
        }
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        IRetrofit iRetrofit = CommentApi.LIZ;
        ((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).addFastComment(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<FastCommentAddResponse>() { // from class: X.05Ia
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.disposable = d;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (e instanceof ApiServerException) {
                    DmtToast.makeNegativeToast(this.a.getContext(), ((ApiServerException) e).getErrorMsg()).show();
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(FastCommentAddResponse fastCommentAddResponse) {
                List<FastCommentText> texts;
                FastCommentAddResponse res = fastCommentAddResponse;
                Intrinsics.checkNotNullParameter(res, "res");
                if (res.status_code == 0) {
                    FastComments fastComments = this.a.curUser.getFastComments();
                    if (fastComments != null && (texts = fastComments.getTexts()) != null) {
                        texts.add(0, new FastCommentText(str, 1, res.LJJLIIIJLLLLLLLZ()));
                    }
                    this.a.getClass();
                    throw null;
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        EditText editText;
        TextView textView;
        DmtButton dmtButton;
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-2, -2);
        }
        DmtButton dmtButton2 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d041c, (ViewGroup) null);
        this.view = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        setContentView(viewInflate);
        View view = this.view;
        Intrinsics.checkNotNull(view);
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(view);
        c1317904z0LIZ.LIZJ.setCornerRadius(Constants.LJIIIZ);
        c1317904z0LIZ.LIZJ();
        View view2 = this.view;
        if (view2 != null) {
            editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fpt);
        } else {
            editText = null;
        }
        this.etInput = editText;
        View view3 = this.view;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._2n7_res_0x7f0aba47);
        } else {
            textView = null;
        }
        this.tvMaxHint = textView;
        View view4 = this.view;
        if (view4 != null) {
            dmtButton = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.be9);
        } else {
            dmtButton = null;
        }
        this.btnConfirm = dmtButton;
        View view5 = this.view;
        if (view5 != null) {
            dmtButton2 = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.btn_cancel);
        }
        this.btnCancel = dmtButton2;
        TextView textView2 = this.tvMaxHint;
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0/");
            sb.append(this.maxWords);
            textView2.setText(StringBuilderCache.release(sb));
        }
        EditText editText2 = this.etInput;
        Intrinsics.checkNotNull(editText2);
        C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(editText2);
        c1317904z0LIZ2.LIZJ.setCornerRadius(Constants.LJI);
        c1317904z0LIZ2.LIZ(R.color.BGInputReverse);
        c1317904z0LIZ2.LIZJ();
        EditText editText3 = this.etInput;
        if (editText3 != null) {
            editText3.addTextChangedListener(new TextWatcher() { // from class: X.05LX
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String strSubstring;
                    Editable text;
                    int length;
                    if (editable == null) {
                        return;
                    }
                    int length2 = 0;
                    int iCodePointCount = Character.codePointCount(editable, 0, editable.length());
                    TextView textView3 = this.a.tvMaxHint;
                    if (textView3 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(iCodePointCount);
                        sb2.append('/');
                        sb2.append(this.a.maxWords);
                        textView3.setText(StringBuilderCache.release(sb2));
                    }
                    KeyboardFastCommentAddDialog keyboardFastCommentAddDialog = this.a;
                    if (iCodePointCount > keyboardFastCommentAddDialog.maxWords) {
                        DmtToast.makeNegativeToast(keyboardFastCommentAddDialog.getContext(), this.a.getContext().getString(R.string.__res_0x7f1109c3, Integer.valueOf(this.a.maxWords))).show();
                        int selectionEnd = Selection.getSelectionEnd(editable);
                        String string = editable.toString();
                        String strSubstring2 = "";
                        if (selectionEnd == 0) {
                            strSubstring = "";
                        } else {
                            strSubstring = string.substring(0, selectionEnd);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        if (selectionEnd != string.length()) {
                            strSubstring2 = string.substring(selectionEnd);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        }
                        int iCodePointCount2 = Character.codePointCount(strSubstring2, 0, strSubstring2.length());
                        StringBuilder sb3 = new StringBuilder();
                        int i = this.a.maxWords - iCodePointCount2;
                        for (int i2 = 0; i2 < i; i2++) {
                            sb3.append(Character.toChars(Character.codePointAt(strSubstring, sb3.length())));
                        }
                        sb3.append(strSubstring2);
                        EditText editText4 = this.a.etInput;
                        if (editText4 != null) {
                            editText4.setText(sb3.toString());
                        }
                        EditText editText5 = this.a.etInput;
                        if (editText5 != null) {
                            text = editText5.getText();
                        } else {
                            text = null;
                        }
                        EditText editText6 = this.a.etInput;
                        if (editText6 != null) {
                            length = editText6.length();
                        } else {
                            length = -strSubstring2.length();
                        }
                        EditText editText7 = this.a.etInput;
                        if (editText7 != null) {
                            length2 = editText7.length();
                        }
                        Selection.setSelection(text, Math.min(length, length2));
                    }
                }
            });
        }
        DmtButton dmtButton3 = this.btnCancel;
        if (dmtButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton3, new ACListenerS40S0100000_2(this, 1619));
        }
        DmtButton dmtButton4 = this.btnConfirm;
        if (dmtButton4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton4, new ACListenerS40S0100000_2(this, 1620));
        }
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.05k8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Task.delay(100L).continueWith(new AContinuationS658S0100000_2(this.a, 0), Task.UI_THREAD_EXECUTOR);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardFastCommentAddDialog(Context context, User curUser, String str, String str2, InterfaceC1294504vE callback) {
        int maxWords;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curUser, "curUser");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.curUser = curUser;
        this.enterFrom = str;
        this.enterMethod = str2;
        FastComments fastComments = curUser.getFastComments();
        if (fastComments != null) {
            maxWords = fastComments.getMaxWords();
        } else {
            maxWords = 20;
        }
        this.maxWords = maxWords;
    }
}
