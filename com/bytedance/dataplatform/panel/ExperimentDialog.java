package com.bytedance.dataplatform.panel;

import X.C05ZO;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentEntity;
import com.bytedance.dataplatform.ExperimentPanelDataManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;

/* loaded from: classes23.dex */
public class ExperimentDialog extends DialogFragment {
    public LinearLayout contentLayout;
    public int position;
    public ExperimentEntity settingKey;
    public C05ZO<Integer> updateAction;

    public static ExperimentDialog newInstance() {
        return new ExperimentDialog();
    }

    public ExperimentDialog position(int i) {
        this.position = i;
        return this;
    }

    public ExperimentDialog settingKey(ExperimentEntity experimentEntity) {
        this.settingKey = experimentEntity;
        return this;
    }

    public ExperimentDialog updateAction(C05ZO<Integer> c05zo) {
        this.updateAction = c05zo;
        return this;
    }

    public void show(FragmentManager fragmentManager) {
        show(fragmentManager, "AbtestDialog");
    }

    private boolean isRootType(Type type) {
        if ((type instanceof Class) && type != Boolean.class && type != Boolean[].class && type != Boolean.TYPE && type != boolean[].class && type != Integer.class && type != Integer[].class && type != Integer.TYPE && type != int[].class && type != Float.class && type != Float[].class && type != Float.TYPE && type != float[].class && type != Long.class && type != Long[].class && type != Long.TYPE && type != long[].class && type != Double.class && type != Double[].class && type != Double.TYPE && type != double[].class && type != String.class && type != String[].class) {
            return false;
        }
        return true;
    }

    public View findSonByTag(ViewGroup viewGroup, Object obj) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) != null && obj == viewGroup.getChildAt(i).getTag()) {
                return viewGroup.getChildAt(i);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, java.lang.String] */
    public <T> T getNewValue(Type type, View view) {
        T t2 = (T) null;
        if (view == null) {
            return null;
        }
        if (!isRootType(type)) {
            try {
                t2 = (T) ((Class) type).newInstance();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.dataplatform.pa.ExperimentDialog", "getNewValue", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            for (Field field : ((Class) type).getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    field.setAccessible(true);
                    try {
                        field.set(t2, getNewValue(field.getType(), findSonByTag((ViewGroup) view, field.getName())));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.dataplatform.pa.ExperimentDialog", "getNewValue", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            return t2;
        }
        ?? r6 = (T) ((EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.value)).getText().toString();
        if (type != Boolean.class && type != Boolean.TYPE) {
            if (type != Integer.class && type != Integer.TYPE) {
                if (type != Long.class && type != Long.TYPE) {
                    if (type != Float.class && type != Float.TYPE) {
                        if (type != Double.class && type != Double.TYPE) {
                            if (type == String.class) {
                                return r6;
                            }
                            try {
                                t2 = (T) ExperimentPanelDataManager.getInstance().parseObject(r6, type);
                                return t2;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.dataplatform.pa.ExperimentDialog", "getNewValue", "java/lang/Exception", ProfileManager.VERSION);
                                return t2;
                            }
                        }
                        try {
                            return (T) Double.valueOf(Double.parseDouble(r6));
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.dataplatform.pa.ExperimentDialog", "getNewValue", "java/lang/Exception", ProfileManager.VERSION);
                            return (T) Double.valueOf(0.0d);
                        }
                    }
                    try {
                        return (T) Float.valueOf(Float.parseFloat(r6));
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.dataplatform.pa.ExperimentDialog", "getNewValue", "java/lang/Exception", ProfileManager.VERSION);
                        return (T) Float.valueOf(0.0f);
                    }
                }
                try {
                    return (T) Long.valueOf(Long.parseLong(r6));
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.dataplatform.pa.ExperimentDialog", "getNewValue", "java/lang/Exception", ProfileManager.VERSION);
                    return (T) 0L;
                }
            }
            try {
                return (T) Integer.valueOf(Integer.parseInt(r6));
            } catch (Exception e7) {
                CatcherTrace.reportThrowable(e7, "c.b.dataplatform.pa.ExperimentDialog", "getNewValue", "java/lang/Exception", ProfileManager.VERSION);
                return (T) 0;
            }
        }
        try {
            return (T) Boolean.valueOf(((CheckedTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3a)).isChecked());
        } catch (Exception e8) {
            CatcherTrace.reportThrowable(e8, "c.b.dataplatform.pa.ExperimentDialog", "getNewValue", "java/lang/Exception", ProfileManager.VERSION);
            return (T) Boolean.FALSE;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        if (this.settingKey == null) {
            dismissAllowingStateLoss();
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d00bc, null, false);
        this.contentLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.du3), new ACListenerS40S0100000_2(this, 1042));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n7g), new ACListenerS40S0100000_2(this, 1043));
        getDialog().requestWindowFeature(1);
        addLayout(this.settingKey.getKey(), this.settingKey.getType(), ExperimentPanelDataManager.getInstance().getExperimentEntityValue(this.settingKey), this.contentLayout, 1);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    private void addLayout(String str, Type type, Object obj, LinearLayout linearLayout, int i) throws Throwable {
        boolean z;
        String string;
        Object obj2;
        String str2 = "c.b.dataplatform.pa.ExperimentDialog";
        if (!isRootType(type)) {
            if (i > 3) {
                return;
            }
            TextView textView = new TextView(getContext());
            textView.setText(str);
            linearLayout.addView(textView);
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            boolean z2 = true;
            linearLayout2.setOrientation(1);
            linearLayout2.setTag(str);
            if (i > 1) {
                linearLayout2.setVisibility(8);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.leftMargin = 100;
            linearLayout.addView(linearLayout2, marginLayoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(linearLayout2, 1044));
            Field[] declaredFields = ((Class) type).getDeclaredFields();
            int length = declaredFields.length;
            int i2 = 0;
            while (i2 < length) {
                Field field = declaredFields[i2];
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        field.setAccessible(z2);
                        obj2 = field.get(obj);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.dataplatform.pa.ExperimentDialog", "addLayout", "java/lang/Exception", ProfileManager.VERSION);
                        obj2 = null;
                    }
                    addLayout(field.getName(), field.getType(), obj2, linearLayout2, i + 1);
                }
                i2++;
                z2 = true;
            }
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d00bb, null, false);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kuo)).setText(str);
        if (type != Boolean.class && type != Boolean.TYPE) {
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.value);
            if (type instanceof Class) {
                string = ((Class) type).getSimpleName();
            } else {
                string = type.toString();
            }
            textView2.setHint(string);
            if (obj instanceof CharSequence) {
                textView2.setText((CharSequence) obj);
            } else {
                textView2.setText(ExperimentPanelDataManager.getInstance().object2Json(obj));
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.value).setVisibility(8);
            CheckedTextView checkedTextView = (CheckedTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b3a);
            checkedTextView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkedTextView, new ACListenerS40S0100000_2(checkedTextView, 1045));
            try {
                str2 = Boolean.parseBoolean(obj.toString());
                z = str2;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, str2, "addLayout", "java/lang/Exception", ProfileManager.VERSION);
                z = false;
            }
            checkedTextView.setText(String.valueOf(z));
            checkedTextView.setChecked(z);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(str);
        linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
