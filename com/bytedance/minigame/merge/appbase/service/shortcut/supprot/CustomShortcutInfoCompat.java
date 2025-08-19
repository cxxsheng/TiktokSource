package com.bytedance.minigame.merge.appbase.service.shortcut.supprot;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class CustomShortcutInfoCompat {
    public ComponentName mActivity;
    public PersistableBundle mBundle;
    public Context mContext;
    public CharSequence mDisabledMessage;
    public CustomIconCompat mIcon;
    public String mId;
    public Intent[] mIntents;
    public CharSequence mLabel;
    public CharSequence mLongLabel;

    public ComponentName getActivity() {
        return this.mActivity;
    }

    public CharSequence getDisabledMessage() {
        return this.mDisabledMessage;
    }

    public String getId() {
        return this.mId;
    }

    public CharSequence getLongLabel() {
        return this.mLongLabel;
    }

    public CharSequence getShortLabel() {
        return this.mLabel;
    }

    public CustomShortcutInfoCompat() {
    }

    public Intent getIntent() {
        return this.mIntents[r1.length - 1];
    }

    public Intent[] getIntents() {
        Intent[] intentArr = this.mIntents;
        return (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
    }

    public static class Builder {
        public final CustomShortcutInfoCompat mInfo;

        public CustomShortcutInfoCompat build() {
            if (!TextUtils.isEmpty(this.mInfo.mLabel)) {
                CustomShortcutInfoCompat customShortcutInfoCompat = this.mInfo;
                Intent[] intentArr = customShortcutInfoCompat.mIntents;
                if (intentArr != null && intentArr.length != 0) {
                    return customShortcutInfoCompat;
                }
                throw new IllegalArgumentException("Shortcut much have an intent");
            }
            throw new IllegalArgumentException("Shortcut much have a non-empty label");
        }

        public Builder setActivity(ComponentName componentName) {
            this.mInfo.mActivity = componentName;
            return this;
        }

        public Builder setDisabledMessage(CharSequence charSequence) {
            this.mInfo.mDisabledMessage = charSequence;
            return this;
        }

        public Builder setExtra(PersistableBundle persistableBundle) {
            this.mInfo.mBundle = persistableBundle;
            return this;
        }

        public Builder setIcon(CustomIconCompat customIconCompat) {
            this.mInfo.mIcon = customIconCompat;
            return this;
        }

        public Builder setIntents(Intent[] intentArr) {
            this.mInfo.mIntents = intentArr;
            return this;
        }

        public Builder setLongLabel(CharSequence charSequence) {
            this.mInfo.mLongLabel = charSequence;
            return this;
        }

        public Builder setShortLabel(CharSequence charSequence) {
            this.mInfo.mLabel = charSequence;
            return this;
        }

        public Builder setIntent(Intent intent) {
            setIntents(new Intent[]{intent});
            return this;
        }

        public Builder(Context context, String str) {
            CustomShortcutInfoCompat customShortcutInfoCompat = new CustomShortcutInfoCompat();
            this.mInfo = customShortcutInfoCompat;
            customShortcutInfoCompat.mContext = context;
            customShortcutInfoCompat.mId = str;
        }
    }

    public ShortcutInfo toShortcutInfo() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.mContext, this.mId).setShortLabel(this.mLabel).setIntents(this.mIntents);
        CustomIconCompat customIconCompat = this.mIcon;
        if (customIconCompat != null) {
            intents.setIcon(customIconCompat.toIcon());
        }
        if (!TextUtils.isEmpty(this.mLongLabel)) {
            intents.setLongLabel(this.mLongLabel);
        }
        if (!TextUtils.isEmpty(this.mDisabledMessage)) {
            intents.setDisabledMessage(this.mDisabledMessage);
        }
        ComponentName componentName = this.mActivity;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        PersistableBundle persistableBundle = this.mBundle;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        return intents.build();
    }

    public Intent addToIntent(Intent intent) {
        intent.putExtra("android.intent.extra.shortcut.INTENT", this.mIntents[r1.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.mLabel.toString());
        CustomIconCompat customIconCompat = this.mIcon;
        if (customIconCompat != null) {
            customIconCompat.addToShortcutIntent(intent);
        }
        return intent;
    }
}
