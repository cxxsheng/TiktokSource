package com.ss.bytertc.audio.device.hwearback.ovm;

/* loaded from: classes41.dex */
public class DefaultHardwareParamsParser implements IHardwareParamsParser {
    private int parseFlags(String str) {
        int i = 0;
        for (String str2 : str.split("\\|")) {
            str2.getClass();
            switch (str2.hashCode()) {
                case -1849380614:
                    if (!str2.equals("AUDIO_OUTPUT_FLAG_FAST")) {
                    }
                    break;
                case -1126076303:
                    if (str2.equals("AUDIO_INPUT_FLAG_FAST")) {
                        i |= 1;
                    } else {
                        continue;
                    }
                case -313407739:
                    if (!str2.equals("AUDIO_INPUT_FLAG_ROW")) {
                    }
                    break;
                case -311213931:
                    if (str2.equals("AUDIO_OUTPUT_FLAG_DEEP_BUFFER")) {
                        i |= 8;
                    } else {
                        continue;
                    }
                default:
            }
            i |= 4;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.bytertc.audio.device.hwearback.ovm.IHardwareParamsParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.bytertc.audio.device.hwearback.ovm.HardwareEarbackParams parse(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.audio.device.hwearback.ovm.DefaultHardwareParamsParser.parse(java.lang.String):com.ss.bytertc.audio.device.hwearback.ovm.HardwareEarbackParams");
    }

    private int parseInt(String str, int i) {
        if (str.equals("default")) {
            return i;
        }
        return Integer.parseInt(str);
    }
}
